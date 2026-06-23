package com.inventeron.examseat.service;

import com.inventeron.examseat.dto.SeatAllocationResponse;
import com.inventeron.examseat.dto.StudentSeatSearchResponse;

public interface AllocationService {
    SeatAllocationResponse generateAllocation();
    SeatAllocationResponse getCurrentAllocation();
    void clearAllocations();
    StudentSeatSearchResponse findStudentSeat(String usn);
    String exportSeatingCsv();
    String exportAttendanceCsv();
}
