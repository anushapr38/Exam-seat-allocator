package com.inventeron.examseat.service.impl;

import com.inventeron.examseat.dto.RoomAllocationView;
import com.inventeron.examseat.dto.SeatAllocationResponse;
import com.inventeron.examseat.dto.SeatView;
import com.inventeron.examseat.dto.StudentSeatSearchResponse;
import com.inventeron.examseat.model.Room;
import com.inventeron.examseat.model.SeatAllocation;
import com.inventeron.examseat.model.Student;
import com.inventeron.examseat.repository.RoomRepository;
import com.inventeron.examseat.repository.SeatAllocationRepository;
import com.inventeron.examseat.repository.StudentRepository;
import com.inventeron.examseat.service.AllocationService;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AllocationServiceImpl implements AllocationService {
    private static final int ROOM_COLUMNS = 3;
    private static final Set<String> CIRCUIT_BRANCHES = Set.of("CS", "CSE", "EC", "ECE", "EE", "EEE", "AI", "IS", "ISE");
    private static final String EMPTY_VALUE = "EMPTY";
    private final StudentRepository studentRepository;
    private final RoomRepository roomRepository;
    private final SeatAllocationRepository seatAllocationRepository;

    public AllocationServiceImpl(
            StudentRepository studentRepository,
            RoomRepository roomRepository,
            SeatAllocationRepository seatAllocationRepository) {
        this.studentRepository = studentRepository;
        this.roomRepository = roomRepository;
        this.seatAllocationRepository = seatAllocationRepository;
    }

    @Override
    @Transactional
    public SeatAllocationResponse generateAllocation() {
        List<Student> students = studentRepository.findAll().stream()
                .sorted(Comparator.comparing(Student::getBranch).thenComparing(Student::getUsn))
                .toList();
        List<Room> rooms = roomRepository.findAll().stream()
                .sorted(Comparator.comparing(Room::getRoomNumber))
                .toList();

        if (students.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No students available for allocation");
        }
        if (rooms.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No rooms configured for allocation");
        }

        seatAllocationRepository.deleteAllInBatch();
        seatAllocationRepository.flush();

        Map<String, Deque<Student>> queues = buildBranchQueues(students);
        List<String> branches = new ArrayList<>(queues.keySet());
        List<String> warnings = new ArrayList<>();
        List<SeatAllocation> generated = new ArrayList<>();
        int remainingStudents = students.size();
        int currentBranchIndex = firstActiveBranchIndex(branches, queues, 0);

        for (int roomIdx = 0; roomIdx < rooms.size() && remainingStudents > 0; roomIdx++) {
            Room room = rooms.get(roomIdx);
            int allocatedInRoom = 0;

            for (int bench = 1; bench <= room.getBenches() && remainingStudents > 0; bench++) {
                Set<String> benchBranches = new HashSet<>();

                for (int seatOnBench = 1; seatOnBench <= room.getSeatsPerBench() && remainingStudents > 0; seatOnBench++) {
                    if (currentBranchIndex < 0) {
                        break;
                    }

                    String selectedBranch = branches.get(currentBranchIndex);
                    Deque<Student> selectedQueue = queues.get(selectedBranch);
                    if (selectedQueue == null || selectedQueue.isEmpty()) {
                        currentBranchIndex = firstActiveBranchIndex(branches, queues, currentBranchIndex + 1);
                        seatOnBench--;
                        continue;
                    }

                    int activeBranchCount = activeBranchCount(queues);
                    if (benchBranches.contains(selectedBranch) && activeBranchCount > 1) {
                        int alternateBranchIndex = nextAvailableDifferentBranchIndex(branches, queues, benchBranches, currentBranchIndex + 1);
                        if (alternateBranchIndex >= 0) {
                            selectedBranch = branches.get(alternateBranchIndex);
                            selectedQueue = queues.get(selectedBranch);
                        } else {
                            continue;
                        }
                    }

                    if (benchBranches.contains(selectedBranch) && activeBranchCount == 1) {
                        warnings.add("Same-branch bench seating was used as a last resort in room "
                                + room.getRoomNumber() + " bench " + bench + ".");
                    }

                    Student student = selectedQueue.pollFirst();
                    benchBranches.add(selectedBranch);
                    remainingStudents--;
                    allocatedInRoom++;
                    generated.add(toSeatAllocation(room, student, bench, seatOnBench, allocatedInRoom));

                    if (selectedBranch.equals(branches.get(currentBranchIndex)) && selectedQueue.isEmpty()) {
                        currentBranchIndex = firstActiveBranchIndex(branches, queues, currentBranchIndex + 1);
                    }
                }
            }
        }

        seatAllocationRepository.saveAll(generated);
        if (generated.size() < students.size()) {
            warnings.add((students.size() - generated.size()) + " students remain unallocated due to room constraints.");
        }

        SeatAllocationResponse response = buildAllocationResponse(generated, rooms);
        response.setWarnings(warnings.stream().distinct().toList());
        return response;
    }

    @Override
    public SeatAllocationResponse getCurrentAllocation() {
        List<Room> rooms = roomRepository.findAll().stream().sorted(Comparator.comparing(Room::getRoomNumber)).toList();
        return buildAllocationResponse(seatAllocationRepository.findAllByOrderByRoomNumberAscOverallSeatNumberAsc(), rooms);
    }

    @Override
    @Transactional
    public void clearAllocations() {
        seatAllocationRepository.deleteAllInBatch();
        seatAllocationRepository.flush();
    }

    @Override
    public StudentSeatSearchResponse findStudentSeat(String usn) {
        SeatAllocation allocation = seatAllocationRepository.findByUsn(usn.toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Seat allocation not found"));
        StudentSeatSearchResponse response = new StudentSeatSearchResponse();
        response.setUsn(allocation.getUsn());
        response.setStudentName(allocation.getStudentName());
        response.setBranch(allocation.getBranch());
        response.setRoomNumber(allocation.getRoomNumber());
        response.setBenchNumber(allocation.getBenchNumber());
        response.setSeatNumberOnBench(allocation.getSeatNumberOnBench());
        response.setRowNumber(allocation.getRowNumber());
        response.setColumnNumber(allocation.getColumnNumber());
        return response;
    }

    @Override
    public String exportSeatingCsv() {
        StringBuilder builder = new StringBuilder("Room,SeatNo,Bench,SeatOnBench,Row,Column,USN,Name,Branch,Subject\n");
        for (SeatAllocation allocation : seatAllocationRepository.findAllByOrderByRoomNumberAscOverallSeatNumberAsc()) {
            builder.append(allocation.getRoomNumber()).append(',')
                    .append(allocation.getOverallSeatNumber()).append(',')
                    .append(allocation.getBenchNumber()).append(',')
                    .append(allocation.getSeatNumberOnBench()).append(',')
                    .append(allocation.getRowNumber()).append(',')
                    .append(allocation.getColumnNumber()).append(',')
                    .append(allocation.getUsn()).append(',')
                    .append(allocation.getStudentName()).append(',')
                    .append(allocation.getBranch()).append(',')
                    .append(allocation.getSubject()).append('\n');
        }
        return builder.toString();
    }

    @Override
    public String exportAttendanceCsv() {
        StringBuilder builder = new StringBuilder("Room,USN,Name,Branch,SeatNo,AttendanceSignature\n");
        for (SeatAllocation allocation : seatAllocationRepository.findAllByOrderByRoomNumberAscOverallSeatNumberAsc()) {
            builder.append(allocation.getRoomNumber()).append(',')
                    .append(allocation.getUsn()).append(',')
                    .append(allocation.getStudentName()).append(',')
                    .append(allocation.getBranch()).append(',')
                    .append(allocation.getOverallSeatNumber()).append(',')
                    .append('\n');
        }
        return builder.toString();
    }

    private Map<String, Deque<Student>> buildBranchQueues(List<Student> students) {
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(Student::getBranch, LinkedHashMap::new, Collectors.toList()));
        Map<String, Deque<Student>> result = new LinkedHashMap<>();
        grouped.entrySet().stream().sorted(Map.Entry.comparingByKey())
                .forEach(entry -> result.put(entry.getKey(), new ArrayDeque<>(entry.getValue())));
        return result;
    }

    private Optional<String> pickBranch(
            List<String> branches,
            Map<String, Deque<Student>> queues,
            Set<String> blocked,
            int startIndex,
            String preferredCategory) {
        for (int offset = 0; offset < branches.size(); offset++) {
            String branch = branches.get((startIndex + offset) % branches.size());
            boolean categoryMatches = preferredCategory == null || preferredCategory.equals(branchCategory(branch));
            if (queues.containsKey(branch) && !queues.get(branch).isEmpty() && !blocked.contains(branch) && categoryMatches) {
                return Optional.of(branch);
            }
        }
        return Optional.empty();
    }

    private SeatAllocation toSeatAllocation(Room room, Student student, int bench, int seatOnBench, int seatNo) {
        SeatAllocation allocation = new SeatAllocation();
        allocation.setRoomNumber(room.getRoomNumber());
        allocation.setBenchNumber(bench);
        allocation.setSeatNumberOnBench(seatOnBench);
        allocation.setOverallSeatNumber(seatNo);
        allocation.setUsn(student.getUsn().toUpperCase());
        allocation.setStudentName(student.getName());
        allocation.setBranch(student.getBranch());
        allocation.setSubject(student.getSubject());
        int totalRows = (int) Math.ceil((double) room.getBenches() / ROOM_COLUMNS);
        allocation.setRowNumber(((bench - 1) % totalRows) + 1);
        allocation.setColumnNumber(((bench - 1) / totalRows) + 1);
        return allocation;
    }

    private SeatAllocationResponse buildAllocationResponse(List<SeatAllocation> allocations, List<Room> rooms) {
        Map<String, List<SeatAllocation>> grouped = allocations.stream()
                .collect(Collectors.groupingBy(SeatAllocation::getRoomNumber, LinkedHashMap::new, Collectors.toList()));
        SeatAllocationResponse response = new SeatAllocationResponse();
        response.setTotalStudents((int) studentRepository.count());
        response.setAllocatedStudents(allocations.size());
        response.setUnallocatedStudents((int) (studentRepository.count() - allocations.size()));

        List<RoomAllocationView> roomViews = new ArrayList<>();
        for (Room room : rooms) {
            RoomAllocationView view = new RoomAllocationView();
            view.setRoomNumber(room.getRoomNumber());
            view.setCapacity(room.getCapacity());
            List<SeatAllocation> roomAllocations = grouped.getOrDefault(room.getRoomNumber(), List.of()).stream()
                    .sorted(Comparator.comparing(SeatAllocation::getOverallSeatNumber))
                    .toList();
            view.setAllocatedCount(roomAllocations.size());
            view.setSeats(buildRoomSeatViews(room, roomAllocations));
            roomViews.add(view);
        }
        response.setRooms(roomViews);
        return response;
    }

    private List<SeatView> buildRoomSeatViews(Room room, List<SeatAllocation> roomAllocations) {
        Map<String, SeatAllocation> byBenchSeat = new HashMap<>();
        for (SeatAllocation allocation : roomAllocations) {
            byBenchSeat.put(allocation.getBenchNumber() + "-" + allocation.getSeatNumberOnBench(), allocation);
        }

        List<SeatView> seats = new ArrayList<>();
        int overallSeatNumber = 1;
        int totalRows = (int) Math.ceil((double) room.getBenches() / ROOM_COLUMNS);
        for (int bench = 1; bench <= room.getBenches(); bench++) {
            int rowNumber = ((bench - 1) % totalRows) + 1;
            int columnNumber = ((bench - 1) / totalRows) + 1;
            for (int seatOnBench = 1; seatOnBench <= room.getSeatsPerBench(); seatOnBench++) {
                SeatAllocation allocation = byBenchSeat.get(bench + "-" + seatOnBench);
                if (allocation != null) {
                    seats.add(toSeatView(allocation));
                } else {
                    SeatView emptySeat = new SeatView();
                    emptySeat.setUsn(EMPTY_VALUE);
                    emptySeat.setName(EMPTY_VALUE);
                    emptySeat.setBranch(EMPTY_VALUE);
                    emptySeat.setSubject("");
                    emptySeat.setEmptySeat(true);
                    emptySeat.setBenchNumber(bench);
                    emptySeat.setSeatNumberOnBench(seatOnBench);
                    emptySeat.setRowNumber(rowNumber);
                    emptySeat.setColumnNumber(columnNumber);
                    emptySeat.setOverallSeatNumber(overallSeatNumber);
                    seats.add(emptySeat);
                }
                overallSeatNumber++;
            }
        }
        return seats;
    }

    private SeatView toSeatView(SeatAllocation allocation) {
        SeatView seatView = new SeatView();
        seatView.setUsn(allocation.getUsn());
        seatView.setName(allocation.getStudentName());
        seatView.setBranch(allocation.getBranch());
        seatView.setSubject(allocation.getSubject());
        seatView.setEmptySeat(false);
        seatView.setBenchNumber(allocation.getBenchNumber());
        seatView.setSeatNumberOnBench(allocation.getSeatNumberOnBench());
        seatView.setRowNumber(allocation.getRowNumber());
        seatView.setColumnNumber(allocation.getColumnNumber());
        seatView.setOverallSeatNumber(allocation.getOverallSeatNumber());
        return seatView;
    }

    private int activeBranchCount(Map<String, Deque<Student>> queues) {
        return (int) queues.values().stream().filter(queue -> !queue.isEmpty()).count();
    }

    private int firstActiveBranchIndex(List<String> branches, Map<String, Deque<Student>> queues, int startIndex) {
        if (branches.isEmpty()) {
            return -1;
        }
        int normalizedStart = Math.max(0, startIndex);
        for (int index = normalizedStart; index < branches.size(); index++) {
            Deque<Student> queue = queues.get(branches.get(index));
            if (queue != null && !queue.isEmpty()) {
                return index;
            }
        }
        return -1;
    }

    private int nextAvailableDifferentBranchIndex(
            List<String> branches,
            Map<String, Deque<Student>> queues,
            Set<String> blockedBranches,
            int startIndex) {
        if (branches.isEmpty()) {
            return -1;
        }
        int normalizedStart = Math.max(0, startIndex);
        for (int index = normalizedStart; index < branches.size(); index++) {
            String branch = branches.get(index);
            Deque<Student> queue = queues.get(branch);
            if (queue != null && !queue.isEmpty() && !blockedBranches.contains(branch)) {
                return index;
            }
        }
        for (int index = 0; index < normalizedStart && index < branches.size(); index++) {
            String branch = branches.get(index);
            Deque<Student> queue = queues.get(branch);
            if (queue != null && !queue.isEmpty() && !blockedBranches.contains(branch)) {
                return index;
            }
        }
        return -1;
    }

    private String preferredCategoryForBench(List<String> benchCategoryHistory) {
        if (benchCategoryHistory.isEmpty()) {
            return null;
        }
        String lastCategory = benchCategoryHistory.get(benchCategoryHistory.size() - 1);
        return "CIRCUIT".equals(lastCategory) ? "NON_CIRCUIT" : "CIRCUIT";
    }

    private String branchCategory(String branch) {
        return CIRCUIT_BRANCHES.contains(branch.toUpperCase()) ? "CIRCUIT" : "NON_CIRCUIT";
    }
}
