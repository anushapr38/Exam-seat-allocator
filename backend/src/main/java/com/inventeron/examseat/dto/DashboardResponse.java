package com.inventeron.examseat.dto;

public class DashboardResponse {
    private long totalStudents;
    private long totalRooms;
    private long allocatedSeats;
    private long totalCapacity;
    private long invigilatorAssignments;
    public long getTotalStudents() { return totalStudents; }
    public void setTotalStudents(long totalStudents) { this.totalStudents = totalStudents; }
    public long getTotalRooms() { return totalRooms; }
    public void setTotalRooms(long totalRooms) { this.totalRooms = totalRooms; }
    public long getAllocatedSeats() { return allocatedSeats; }
    public void setAllocatedSeats(long allocatedSeats) { this.allocatedSeats = allocatedSeats; }
    public long getTotalCapacity() { return totalCapacity; }
    public void setTotalCapacity(long totalCapacity) { this.totalCapacity = totalCapacity; }
    public long getInvigilatorAssignments() { return invigilatorAssignments; }
    public void setInvigilatorAssignments(long invigilatorAssignments) { this.invigilatorAssignments = invigilatorAssignments; }
}
