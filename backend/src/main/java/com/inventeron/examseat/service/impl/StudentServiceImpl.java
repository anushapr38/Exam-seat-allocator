package com.inventeron.examseat.service.impl;

import com.inventeron.examseat.dto.StudentRequest;
import com.inventeron.examseat.model.Student;
import com.inventeron.examseat.repository.StudentRepository;
import com.inventeron.examseat.service.StudentService;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll().stream()
                .sorted(Comparator.comparing(Student::getBranch).thenComparing(Student::getUsn))
                .toList();
    }

    @Override
    public Student createStudent(StudentRequest request) {
        Student student = studentRepository.findByUsn(request.getUsn().trim()).orElseGet(Student::new);
        student.setUsn(request.getUsn().trim().toUpperCase());
        String name = request.getName() == null || request.getName().isBlank()
                ? request.getUsn().trim().toUpperCase()
                : request.getName().trim();
        String subject = request.getSubject() == null || request.getSubject().isBlank()
                ? "UNASSIGNED"
                : request.getSubject().trim();
        Integer yearOfStudy = request.getYearOfStudy() == null ? 1 : request.getYearOfStudy();

        student.setName(name);
        student.setBranch(request.getBranch().trim().toUpperCase());
        student.setYearOfStudy(yearOfStudy);
        student.setSubject(subject);
        return studentRepository.save(student);
    }

    @Override
    public List<Student> uploadCsv(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CSV file is required");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            return reader.lines()
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .map(line -> line.split(","))
                    .filter(parts -> parts.length >= 2)
                    .map(parts -> {
                        StudentRequest request = new StudentRequest();
                        request.setUsn(parts[0].trim());
                        if (parts.length >= 5) {
                            request.setName(parts[1].trim());
                            request.setBranch(parts[2].trim());
                            request.setYearOfStudy(Integer.parseInt(parts[3].trim()));
                            request.setSubject(parts[4].trim());
                        } else {
                            request.setBranch(parts[1].trim());
                            request.setName(parts[0].trim());
                            request.setYearOfStudy(1);
                            request.setSubject("UNASSIGNED");
                        }
                        return createStudent(request);
                    })
                    .toList();
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unable to parse CSV file");
        }
    }
}
