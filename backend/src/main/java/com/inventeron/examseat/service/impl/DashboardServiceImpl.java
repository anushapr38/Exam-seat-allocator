package com.inventeron.examseat.service.impl;

import com.inventeron.examseat.dto.DashboardResponse;
import com.inventeron.examseat.repository.InvigilatorAssignmentRepository;
import com.inventeron.examseat.repository.RoomRepository;
import com.inventeron.examseat.repository.SeatAllocationRepository;
import com.inventeron.examseat.repository.StudentRepository;
import com.inventeron.examseat.service.DashboardService;
import org.springframework.stereotype.Service;

@Service
public class DashboardServiceImpl implements DashboardService {
    private final StudentRepository studentRepository;
    private final RoomRepository roomRepository;
    private final SeatAllocationRepository seatAllocationRepository;
    private final InvigilatorAssignmentRepository invigilatorAssignmentRepository;

    public DashboardServiceImpl(
            StudentRepository studentRepository,
            RoomRepository roomRepository,
            SeatAllocationRepository seatAllocationRepository,
            InvigilatorAssignmentRepository invigilatorAssignmentRepository) {
        this.studentRepository = studentRepository;
        this.roomRepository = roomRepository;
        this.seatAllocationRepository = seatAllocationRepository;
        this.invigilatorAssignmentRepository = invigilatorAssignmentRepository;
    }

    @Override
    public DashboardResponse getDashboard() {
        DashboardResponse response = new DashboardResponse();
        response.setTotalStudents(studentRepository.count());
        response.setTotalRooms(roomRepository.count());
        response.setAllocatedSeats(seatAllocationRepository.count());
        response.setTotalCapacity(roomRepository.findAll().stream().mapToLong(Room -> Room.getCapacity()).sum());
        response.setInvigilatorAssignments(invigilatorAssignmentRepository.count());
        return response;
    }
}
