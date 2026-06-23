package com.inventeron.examseat.service.impl;

import com.inventeron.examseat.dto.InvigilatorRequest;
import com.inventeron.examseat.model.InvigilatorAssignment;
import com.inventeron.examseat.repository.InvigilatorAssignmentRepository;
import com.inventeron.examseat.service.InvigilatorService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class InvigilatorServiceImpl implements InvigilatorService {
    private final InvigilatorAssignmentRepository repository;

    public InvigilatorServiceImpl(InvigilatorAssignmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<InvigilatorAssignment> getAssignments() {
        return repository.findAllByOrderByExamDateAscRoomNumberAsc();
    }

    @Override
    public InvigilatorAssignment createAssignment(InvigilatorRequest request) {
        InvigilatorAssignment assignment = new InvigilatorAssignment();
        assignment.setFacultyName(request.getFacultyName().trim());
        assignment.setFacultyCode(request.getFacultyCode().trim().toUpperCase());
        assignment.setRoomNumber(request.getRoomNumber().trim().toUpperCase());
        assignment.setExamDate(request.getExamDate().trim());
        return repository.save(assignment);
    }
}
