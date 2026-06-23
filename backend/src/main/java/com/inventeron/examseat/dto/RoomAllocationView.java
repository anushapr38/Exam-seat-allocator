package com.inventeron.examseat.dto;

import java.util.ArrayList;
import java.util.List;

public class RoomAllocationView {
    private String roomNumber;
    private Integer capacity;
    private Integer allocatedCount;
    private List<SeatView> seats = new ArrayList<>();
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Integer getAllocatedCount() { return allocatedCount; }
    public void setAllocatedCount(Integer allocatedCount) { this.allocatedCount = allocatedCount; }
    public List<SeatView> getSeats() { return seats; }
    public void setSeats(List<SeatView> seats) { this.seats = seats; }
}
