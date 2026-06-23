package com.inventeron.examseat.config;

import com.inventeron.examseat.model.InvigilatorAssignment;
import com.inventeron.examseat.model.Role;
import com.inventeron.examseat.model.Room;
import com.inventeron.examseat.model.Student;
import com.inventeron.examseat.model.User;
import com.inventeron.examseat.repository.InvigilatorAssignmentRepository;
import com.inventeron.examseat.repository.RoomRepository;
import com.inventeron.examseat.repository.StudentRepository;
import com.inventeron.examseat.repository.UserRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(
            UserRepository userRepository,
            StudentRepository studentRepository,
            RoomRepository roomRepository,
            InvigilatorAssignmentRepository invigilatorAssignmentRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.saveAll(List.of(user("admin", "admin123", Role.ADMIN), user("staff", "staff123", Role.STAFF)));
            }

            if (roomRepository.count() == 0) {
                roomRepository.saveAll(List.of(room("A101", 12, 2), room("A102", 12, 2), room("B201", 15, 2), room("C301", 18, 2)));
            }

            if (studentRepository.count() == 0) {
                studentRepository.saveAll(List.of(
                        student("1CS001", "Aarav Kumar", "CSE", 3, "Operating Systems"),
                        student("1CS002", "Ananya Singh", "CSE", 3, "Operating Systems"),
                        student("1CS003", "Arjun Rao", "CSE", 3, "Operating Systems"),
                        student("1CS004", "Bhavya Nair", "CSE", 3, "Operating Systems"),
                        student("1EC001", "Diya Menon", "ECE", 3, "Signals"),
                        student("1EC002", "Farhan Ali", "ECE", 3, "Signals"),
                        student("1EC003", "Gauri Das", "ECE", 3, "Signals"),
                        student("1EC004", "Harsh Patil", "ECE", 3, "Signals"),
                        student("1ME001", "Ishaan Jain", "ME", 3, "Thermodynamics"),
                        student("1ME002", "Jiya Shah", "ME", 3, "Thermodynamics"),
                        student("1ME003", "Kabir Bhat", "ME", 3, "Thermodynamics"),
                        student("1CE001", "Lavanya P", "CE", 3, "Structures"),
                        student("1CE002", "Manav G", "CE", 3, "Structures"),
                        student("1CE003", "Navya K", "CE", 3, "Structures"),
                        student("1IS001", "Omkar S", "ISE", 3, "DBMS"),
                        student("1IS002", "Prerna V", "ISE", 3, "DBMS"),
                        student("1IS003", "Rahul T", "ISE", 3, "DBMS"),
                        student("1EE001", "Sara P", "EEE", 3, "Machines"),
                        student("1EE002", "Tanmay R", "EEE", 3, "Machines"),
                        student("1BT001", "Uday B", "BT", 3, "Genetics")));
            }

            if (invigilatorAssignmentRepository.count() == 0) {
                InvigilatorAssignment assignment = new InvigilatorAssignment();
                assignment.setFacultyName("Dr. Meera Iyer");
                assignment.setFacultyCode("FAC101");
                assignment.setRoomNumber("A101");
                assignment.setExamDate("2026-04-15");
                invigilatorAssignmentRepository.save(assignment);
            }
        };
    }

    private User user(String username, String password, Role role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        return user;
    }

    private Room room(String roomNumber, int benches, int seatsPerBench) {
        Room room = new Room();
        room.setRoomNumber(roomNumber);
        room.setBenches(benches);
        room.setSeatsPerBench(seatsPerBench);
        room.computeCapacity();
        return room;
    }

    private Student student(String usn, String name, String branch, int year, String subject) {
        Student student = new Student();
        student.setUsn(usn);
        student.setName(name);
        student.setBranch(branch);
        student.setYearOfStudy(year);
        student.setSubject(subject);
        return student;
    }
}
