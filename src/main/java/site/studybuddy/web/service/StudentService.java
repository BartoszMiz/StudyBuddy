package site.studybuddy.web.service;

import site.studybuddy.web.model.Student;
import java.util.Optional;

public interface StudentService {
    Student registerStudent(Student student);
    Optional<Student> findByEmail(String email);
    Optional<Student> findById(Long id);
    void updateProfile(Long studentId, String bio, String profilePicUrl);
}