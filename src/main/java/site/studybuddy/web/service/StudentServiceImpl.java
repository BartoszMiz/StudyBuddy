package site.studybuddy.web.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.model.VerificationToken;
import site.studybuddy.web.repository.StudentRepository;
import site.studybuddy.web.repository.VerificationTokenRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final VerificationTokenRepository tokenRepository;
    private final EmailServicelmpl emailService;

    @Value("${base-url}")
    private String baseUrl;

    public StudentServiceImpl(StudentRepository studentRepository, VerificationTokenRepository tokenRepository, EmailServicelmpl emailService) {
        this.studentRepository = studentRepository;
        this.tokenRepository = tokenRepository;
        this.emailService = emailService;
    }

    @Transactional
    @Override
    public Student registerStudent(Student student) {
        // password encoding here in the future
        student.setRegistrationDate(LocalDate.now());
        student.setVerified(false);
        studentRepository.save(student);
        String token = UUID.randomUUID().toString();
        VerificationToken verificationToken = new VerificationToken(
                token,
                student,
                LocalDateTime.now().plusMinutes(15)
        );
        String link = baseUrl + "/verify?token=" + token;
        emailService.send(student.getEmail(), buildEmail(student.getUsername(), link));
        tokenRepository.save(verificationToken);
        return student;
    }

    public String buildEmail(String name, String link)
    {
        return """
            <p>Hello %s,</p>
            <p>Please verify your account by clicking the link below.
               It will be active for the next 15 minutes.</p>
            <p><a href="%s">Click here</a></p>
            <p>We're happy to have you on board!<br>
               <strong>StudyBuddy Team</strong></p>
    """.formatted(name, link);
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