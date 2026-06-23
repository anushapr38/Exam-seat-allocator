package com.inventeron.examseat.service.impl;

import com.inventeron.examseat.dto.RoomRequest;
import com.inventeron.examseat.model.Room;
import com.inventeron.examseat.repository.RoomRepository;
import com.inventeron.examseat.service.RoomService;
import java.util.Comparator;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll().stream().sorted(Comparator.comparing(Room::getRoomNumber)).toList();
    }

    @Override
    public Room createRoom(RoomRequest request) {
        Room room = new Room();
        room.setRoomNumber(request.getRoomNumber().trim().toUpperCase());
        room.setBenches(request.getBenches());
        room.setSeatsPerBench(request.getSeatsPerBench());
        return roomRepository.save(room);
    }

    @Override
    public Room updateRoom(Long id, RoomRequest request) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));
        room.setRoomNumber(request.getRoomNumber().trim().toUpperCase());
        room.setBenches(request.getBenches());
        room.setSeatsPerBench(request.getSeatsPerBench());
        return roomRepository.save(room);
    }

    @Override
    public void deleteRoom(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found");
        }
        roomRepository.deleteById(id);
    }
}
