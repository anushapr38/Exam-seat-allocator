package com.inventeron.examseat.repository;

import com.inventeron.examseat.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
