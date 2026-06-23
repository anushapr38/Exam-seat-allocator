package com.inventeron.examseat.controller;

import com.inventeron.examseat.dto.SeatAllocationResponse;
import com.inventeron.examseat.dto.StudentSeatSearchResponse;
import com.inventeron.examseat.service.AllocationService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {
    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @PostMapping("/generate")
    public SeatAllocationResponse generate() {
        return allocationService.generateAllocation();
    }

    @GetMapping
    public SeatAllocationResponse getCurrent() {
        return allocationService.getCurrentAllocation();
    }

    @DeleteMapping
    public ResponseEntity<Void> clear() {
        allocationService.clearAllocations();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/{usn}")
    public StudentSeatSearchResponse search(@PathVariable String usn) {
        return allocationService.findStudentSeat(usn);
    }

    @GetMapping("/export/seating")
    public ResponseEntity<String> exportSeating() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=seating-plan.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(allocationService.exportSeatingCsv());
    }

    @GetMapping("/export/attendance")
    public ResponseEntity<String> exportAttendance() {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=attendance-sheet.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(allocationService.exportAttendanceCsv());
    }
}
