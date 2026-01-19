package site.studybuddy.web.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.repository.StudentRepository;

import java.time.LocalDate;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public Student registerStudent(Student student) {
        // password encoding here in the future
        student.setRegistrationDate(LocalDate.now());
        student.setVerified(false);
        return studentRepository.save(student);
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public void updateProfile(Long studentId, String bio, String profilePicUrl) {
        studentRepository.findById(studentId).ifPresent(student -> {
            student.setBiography(bio);
            if(profilePicUrl != null) student.setProfilePicUrl(profilePicUrl);
            studentRepository.save(student);
        });
    }
}