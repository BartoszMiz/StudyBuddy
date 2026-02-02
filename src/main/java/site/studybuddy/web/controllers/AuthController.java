package site.studybuddy.web.controllers;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import site.studybuddy.web.dtos.RegistrationData;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.model.VerificationToken;
import site.studybuddy.web.repository.StudentRepository;
import site.studybuddy.web.repository.VerificationTokenRepository;
import site.studybuddy.web.service.StudentService;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class AuthController {
    private final StudentRepository studentRepository;
    private final StudentService studentService;
    private final PasswordEncoder passwordEncoder;
    private VerificationTokenRepository verificationTokenRepository;

    public AuthController(StudentRepository studentRepository, StudentService studentService, PasswordEncoder passwordEncoder, VerificationTokenRepository verificationTokenRepository) {
        this.studentRepository = studentRepository;
        this.studentService = studentService;
        this.passwordEncoder = passwordEncoder;
        this.verificationTokenRepository = verificationTokenRepository;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/logout")
    public String logout() {
        return "logout";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("data", new RegistrationData());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("data") RegistrationData data, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("data", data);
            return "register";
        }

        if (!data.getPassword().equals(data.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "password.mismatch", "The passwords do not match");
            model.addAttribute("data", data);
            return "register";
        }

        if (studentRepository.existsByEmail(data.getEmail())) {
            bindingResult.rejectValue("email", "email.exists", "The email already exists");
            model.addAttribute("data", data);
            return "register";
        }

        if (studentRepository.existsByUsername(data.getUsername())) {
            bindingResult.rejectValue("username", "username.exists", "The username already exists");
            model.addAttribute("data", data);
            return "register";
        }

        studentService.registerStudent(Student.builder()
            .username(data.getUsername())
                .email(data.getEmail())
                .password(passwordEncoder.encode(data.getPassword()))
                .build()
        );

        return "redirect:/register?notice";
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

                // TODO: return "some page with a communicate to log in?";
            }
            else
            {
                // TODO: return "some page with the info link is expired?";
            }
        }
        return "redirect:/index";
    }
}
