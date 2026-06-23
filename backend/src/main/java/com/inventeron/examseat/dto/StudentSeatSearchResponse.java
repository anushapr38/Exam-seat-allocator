package com.inventeron.examseat.dto;

public class StudentSeatSearchResponse {
    private String usn;
    private String studentName;
    private String branch;
    private String roomNumber;
    private Integer benchNumber;
    private Integer seatNumberOnBench;
    private Integer rowNumber;
    private Integer columnNumber;
    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public Integer getBenchNumber() { return benchNumber; }
    public void setBenchNumber(Integer benchNumber) { this.benchNumber = benchNumber; }
    public Integer getSeatNumberOnBench() { return seatNumberOnBench; }
    public void setSeatNumberOnBench(Integer seatNumberOnBench) { this.seatNumberOnBench = seatNumberOnBench; }
    public Integer getRowNumber() { return rowNumber; }
    public void setRowNumber(Integer rowNumber) { this.rowNumber = rowNumber; }
    public Integer getColumnNumber() { return columnNumber; }
    public void setColumnNumber(Integer columnNumber) { this.columnNumber = columnNumber; }
}
