package com.inventeron.examseat.service;

import com.inventeron.examseat.dto.StudentRequest;
import com.inventeron.examseat.model.Student;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface StudentService {
    List<Student> getAllStudents();
    Student createStudent(StudentRequest request);
    List<Student> uploadCsv(MultipartFile file);
}
