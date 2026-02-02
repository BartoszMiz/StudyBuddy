package site.studybuddy.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import site.studybuddy.web.dtos.PostViewDto;
import site.studybuddy.web.model.Post;
import site.studybuddy.web.service.PostService;
import site.studybuddy.web.service.StudentService;

import java.security.Principal;
import java.util.Comparator;
import java.util.Objects;

@Controller
public class IndexController {
    private final StudentService studentService;
    private final PostService postService;

    public IndexController(StudentService studentService, PostService postService) {
        this.studentService = studentService;
        this.postService = postService;
    }

    @GetMapping({"", "/", "/index"})
    public String index(Model model, Principal principal) {
        var posts = postService.getAllPosts().reversed();

        // DB queries go BRRRRRRR!
        var dtos = posts.stream().map(post -> {
            if (principal == null) {
                return new PostViewDto(post, false);
            }

            var wasLiked = post.getLikes().stream()
                    .anyMatch(like -> Objects.equals(like.getAddedBy().getUsername(), principal.getName()));
            return new PostViewDto(post, wasLiked);
        }).toList();

        model.addAttribute("postViews", dtos);
        return "index";
    }
}
