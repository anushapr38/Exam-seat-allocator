package com.inventeron.examseat.dto;

import java.util.ArrayList;
import java.util.List;

public class SeatAllocationResponse {
    private Integer totalStudents;
    private Integer allocatedStudents;
    private Integer unallocatedStudents;
    private List<String> warnings = new ArrayList<>();
    private List<RoomAllocationView> rooms = new ArrayList<>();
    public Integer getTotalStudents() { return totalStudents; }
    public void setTotalStudents(Integer totalStudents) { this.totalStudents = totalStudents; }
    public Integer getAllocatedStudents() { return allocatedStudents; }
    public void setAllocatedStudents(Integer allocatedStudents) { this.allocatedStudents = allocatedStudents; }
    public Integer getUnallocatedStudents() { return unallocatedStudents; }
    public void setUnallocatedStudents(Integer unallocatedStudents) { this.unallocatedStudents = unallocatedStudents; }
    public List<String> getWarnings() { return warnings; }
    public void setWarnings(List<String> warnings) { this.warnings = warnings; }
    public List<RoomAllocationView> getRooms() { return rooms; }
    public void setRooms(List<RoomAllocationView> rooms) { this.rooms = rooms; }
}
