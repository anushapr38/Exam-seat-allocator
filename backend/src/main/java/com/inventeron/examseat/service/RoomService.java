package com.inventeron.examseat.service;

import com.inventeron.examseat.dto.RoomRequest;
import com.inventeron.examseat.model.Room;
import java.util.List;

public interface RoomService {
    List<Room> getAllRooms();
    Room createRoom(RoomRequest request);
    Room updateRoom(Long id, RoomRequest request);
    void deleteRoom(Long id);
}
