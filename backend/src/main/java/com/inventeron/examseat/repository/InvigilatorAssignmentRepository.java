package com.inventeron.examseat.repository;

import com.inventeron.examseat.model.InvigilatorAssignment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvigilatorAssignmentRepository extends JpaRepository<InvigilatorAssignment, Long> {
    List<InvigilatorAssignment> findAllByOrderByExamDateAscRoomNumberAsc();
}
