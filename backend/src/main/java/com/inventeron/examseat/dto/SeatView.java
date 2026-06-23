package com.inventeron.examseat.dto;

public class SeatView {
    private String usn;
    private String name;
    private String branch;
    private String subject;
    private Boolean emptySeat;
    private Integer benchNumber;
    private Integer seatNumberOnBench;
    private Integer rowNumber;
    private Integer columnNumber;
    private Integer overallSeatNumber;
    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public Boolean getEmptySeat() { return emptySeat; }
    public void setEmptySeat(Boolean emptySeat) { this.emptySeat = emptySeat; }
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
}
