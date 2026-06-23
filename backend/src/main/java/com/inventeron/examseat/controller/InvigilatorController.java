package com.inventeron.examseat.controller;

import com.inventeron.examseat.dto.InvigilatorRequest;
import com.inventeron.examseat.model.InvigilatorAssignment;
import com.inventeron.examseat.service.InvigilatorService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/invigilators")
public class InvigilatorController {
    private final InvigilatorService invigilatorService;

    public InvigilatorController(InvigilatorService invigilatorService) {
        this.invigilatorService = invigilatorService;
    }

    @GetMapping
    public List<InvigilatorAssignment> getAssignments() {
        return invigilatorService.getAssignments();
    }

    @PostMapping
    public InvigilatorAssignment createAssignment(@Valid @RequestBody InvigilatorRequest request) {
        return invigilatorService.createAssignment(request);
    }
}
