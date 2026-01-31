package site.studybuddy.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.model.VerificationToken;
import site.studybuddy.web.repository.StudentRepository;
import site.studybuddy.web.repository.VerificationTokenRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class VerificationController {
    private final VerificationTokenRepository verificationTokenRepository;
    private final StudentRepository studentRepository;

    public VerificationController(VerificationTokenRepository verificationTokenRepository, StudentRepository studentRepository) {
        this.verificationTokenRepository = verificationTokenRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping({"/verify"})
    @Transactional
    public String verifyAccount(@RequestParam("token") String token)
    {
        Optional<VerificationToken> verificationTokenOptional = verificationTokenRepository.findByToken(token);
        if(verificationTokenOptional.isPresent())
        {
            VerificationToken verificationToken = verificationTokenOptional.get();
            if(LocalDateTime.now().isBefore(verificationToken.getExpiresAt()) && verificationToken.getConfirmedAt() == null)
            {
                Student student = verificationToken.getStudent();
                student.setVerified(true);
                verificationToken.setConfirmedAt(LocalDateTime.now());
                studentRepository.save(student);
                verificationTokenRepository.save(verificationToken);
                //return "some page with a communicate to log in?";
            }
            else
            {
                //return "some page with the info link is expired?";
            }
        }
        return "/index";
    }
}
