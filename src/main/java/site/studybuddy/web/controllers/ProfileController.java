package site.studybuddy.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import site.studybuddy.web.repository.StudentRepository;
import site.studybuddy.web.service.StudentService;

import java.security.Principal;

@Controller
@RequestMapping("/profile")
public class ProfileController {
    private final StudentRepository studentRepository;

    public ProfileController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    @GetMapping({"", "/"})
    public String profile(Principal principal, Model model) {
        var student = studentRepository.findByUsername(principal.getName());
        if (student.isEmpty()) {
            return "redirect:/";
        }

        model.addAttribute("username", student.get().getUsername());
        model.addAttribute("registeredOn",student.get().getRegistrationDate());
        model.addAttribute("verified",student.get().isVerified());
        return "profile";
    }

    // TODO: profile edit
}
