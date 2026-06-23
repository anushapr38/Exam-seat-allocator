package com.inventeron.examseat.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentRequest {
    @NotBlank private String usn;
    @NotBlank private String name;
    @NotBlank private String branch;
    @NotNull @Min(1) private Integer yearOfStudy;
    @NotBlank private String subject;
    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public Integer getYearOfStudy() { return yearOfStudy; }
    public void setYearOfStudy(Integer yearOfStudy) { this.yearOfStudy = yearOfStudy; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
}
