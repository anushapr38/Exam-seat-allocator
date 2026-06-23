package com.inventeron.examseat.service;

import com.inventeron.examseat.dto.InvigilatorRequest;
import com.inventeron.examseat.model.InvigilatorAssignment;
import java.util.List;

public interface InvigilatorService {
    List<InvigilatorAssignment> getAssignments();
    InvigilatorAssignment createAssignment(InvigilatorRequest request);
}
