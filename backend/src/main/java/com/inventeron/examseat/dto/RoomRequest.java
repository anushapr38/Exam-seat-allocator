package com.inventeron.examseat.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RoomRequest {
    @NotBlank private String roomNumber;
    @NotNull @Min(1) private Integer benches;
    @NotNull @Min(1) private Integer seatsPerBench;
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Integer getBenches() { return benches; }
    public void setBenches(Integer benches) { this.benches = benches; }
    public Integer getSeatsPerBench() { return seatsPerBench; }
    public void setSeatsPerBench(Integer seatsPerBench) { this.seatsPerBench = seatsPerBench; }
}
