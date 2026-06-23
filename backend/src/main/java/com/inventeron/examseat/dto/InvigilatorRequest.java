package com.inventeron.examseat.dto;

import jakarta.validation.constraints.NotBlank;

public class InvigilatorRequest {
    @NotBlank private String facultyName;
    @NotBlank private String facultyCode;
    @NotBlank private String roomNumber;
    @NotBlank private String examDate;
    public String getFacultyName() { return facultyName; }
    public void setFacultyName(String facultyName) { this.facultyName = facultyName; }
    public String getFacultyCode() { return facultyCode; }
    public void setFacultyCode(String facultyCode) { this.facultyCode = facultyCode; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public String getExamDate() { return examDate; }
    public void setExamDate(String examDate) { this.examDate = examDate; }
}
