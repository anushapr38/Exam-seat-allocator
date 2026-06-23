package com.inventeron.examseat.repository;

import com.inventeron.examseat.model.SeatAllocation;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatAllocationRepository extends JpaRepository<SeatAllocation, Long> {
    List<SeatAllocation> findAllByOrderByRoomNumberAscOverallSeatNumberAsc();
    Optional<SeatAllocation> findByUsn(String usn);
}
