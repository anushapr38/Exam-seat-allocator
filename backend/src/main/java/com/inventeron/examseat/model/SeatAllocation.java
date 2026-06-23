package com.inventeron.examseat.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "seat_allocations")
public class SeatAllocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String roomNumber;
    @Column(nullable = false) private Integer benchNumber;
    @Column(nullable = false) private Integer seatNumberOnBench;
    @Column(name = "seat_row", nullable = false) private Integer rowNumber;
    @Column(name = "seat_column", nullable = false) private Integer columnNumber;
    @Column(nullable = false) private Integer overallSeatNumber;
    @Column(nullable = false, unique = true) private String usn;
    @Column(nullable = false) private String branch;
    @Column(nullable = false) private String studentName;
    @Column(nullable = false) private String subject;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public Integer getOverallSeatNumber() { return overallSeatNumber; }
    public void setOverallSeatNumber(Integer overallSeatNumber) { this.overallSeatNumber = overallSeatNumber; }
    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
}
