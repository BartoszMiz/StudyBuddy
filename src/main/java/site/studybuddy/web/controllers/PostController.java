package site.studybuddy.web.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import site.studybuddy.web.dtos.ReplyDto;
import site.studybuddy.web.model.Post;
import site.studybuddy.web.model.PostLike;
import site.studybuddy.web.model.PostLikeId;
import site.studybuddy.web.repository.CategoryRepository;
import site.studybuddy.web.repository.LikeRepository;
import site.studybuddy.web.repository.PostRepository;
import site.studybuddy.web.repository.StudentRepository;
import site.studybuddy.web.service.PostService;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Objects;

@Controller
@RequestMapping("/posts")
public class PostController {
    private final PostRepository postRepository;
    private final PostService postService;
    private final CategoryRepository categoryRepository;
    private final StudentRepository studentRepository;
    private final LikeRepository likeRepository;

    public PostController(PostRepository postRepository, PostService postService, CategoryRepository categoryRepository, StudentRepository studentRepository, LikeRepository likeRepository) {
        this.postRepository = postRepository;
        this.postService = postService;
        this.categoryRepository = categoryRepository;
        this.studentRepository = studentRepository;
        this.likeRepository = likeRepository;
    }

    @GetMapping("/create")
    public String create(Model model) {
        var categories = categoryRepository.findAll();
        model.addAttribute("categories", categories);
        model.addAttribute("post", new Post());
        return "create-post";
    }

    @PostMapping("/create")
    public String createPost(@Valid @ModelAttribute Post post, BindingResult bindingResult, Model model, Principal principal) {
       if (bindingResult.hasErrors()) {
           var categories = categoryRepository.findAll();
           model.addAttribute("categories", categories);
           model.addAttribute("post", post);
           return "create-post";
       }

       var student = studentRepository.findByUsername(principal.getName());
       if (student.isEmpty()) {
           return "redirect:/";
       }

       if (post.getCategory() == null) {
           bindingResult.rejectValue("category", "post.category.required", "Category is required");
           var categories = categoryRepository.findAll();
           model.addAttribute("categories", categories);
           model.addAttribute("post", post);
           return "create-post";
       }

       postService.createPost(post.getTitle(), post.getBody(), post.getCategory().getName(), student.get().getId());
       return "redirect:/";
    }

    @PostMapping("{id}/like")
    @Transactional
    public String like(@PathVariable Long id, Principal principal, @RequestParam String origin) {
        var student = studentRepository.findByUsername(principal.getName());
        if (student.isEmpty()) {
            return "redirect:/";
        }

        if (likeRepository.existsByPostIdAndAddedById(id, student.get().getId())) {
            likeRepository.deleteByPostIdAndAddedById(id, student.get().getId());
            if (origin != null && !origin.isEmpty()) {
                return "redirect:" + origin;
            }
            
            return "redirect:/#post-" + id;
        }

        var post = postRepository.findById(id);
        if (post.isEmpty()) {
            return "redirect:/";
        }

        var like = PostLike.builder()
                .id(new PostLikeId(student.get().getId(), id))
                .post(post.get())
                .addedBy(student.get())
                .addedAt(LocalDateTime.now())
                .build();

        likeRepository.save(like);
        if (origin != null && !origin.isEmpty()) {
            return "redirect:" + origin;
        }
        return "redirect:/#post-" + post.get().getId();
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model, Principal principal) {
        var post = postRepository.findById(id);
        if (post.isEmpty()) {
            return "redirect:/";
        }

        if (principal == null) {
            model.addAttribute("showDelete", false);
            model.addAttribute("wasLiked", false);
        } else {
            var student = studentRepository.findByUsername(principal.getName());
            if (student.isEmpty()) {
                model.addAttribute("showDelete", false);
                model.addAttribute("wasLiked", false);
            } else {
                model.addAttribute("showDelete", post.get().getCreator().getUsername().equals(student.get().getUsername()));
                var wasLiked = post.get().getLikes().stream()
                        .anyMatch(like -> Objects.equals(like.getAddedBy().getUsername(), principal.getName()));
                model.addAttribute("wasLiked", wasLiked);
            }
        }

        model.addAttribute("post", post.get());
        model.addAttribute("replyDto", new ReplyDto(post.get().getId(), null));
        return "view-post";
    }

    @PostMapping("/{id}/reply")
    public String addReply(@PathVariable Long id, @ModelAttribute ReplyDto reply, BindingResult bindingResult, Principal principal, Model model) {
        var post = postRepository.findById(id);

        if (principal == null) {
            return "redirect:/posts/" + id;
        }

        var student = studentRepository.findByUsername(principal.getName());

        if (post.isEmpty()) {
            return "redirect:/";
        }

        if (student.isEmpty()) {
            model.addAttribute("post", post.get());
            model.addAttribute("replyDto", reply);
            return "view-post";
        }

        if (reply.body().isEmpty()) {
            bindingResult.rejectValue("body", "reply.body.required", "Body is required");
            model.addAttribute("post", post.get());
            model.addAttribute("replyDto", reply);
            return "view-post";
        }

        postService.addComment(reply.postId(), reply.body(), student.get().getId());

        return "redirect:/posts/" + post.get().getId();
    }

    @PostMapping("{id}/delete")
    @Transactional
    public String deletePost(@PathVariable Long id, Principal principal) {
        var post = postRepository.findById(id);
        var student = studentRepository.findByUsername(principal.getName());
        if (post.isEmpty()) {
            return "redirect:/posts/" + id;
        }

        if (student.isEmpty()) {
            return "redirect:/posts/" + id;
        }

        if (!post.get().getCreator().equals(student.get())) {
            return "redirect:/posts/" + id;
        }

        likeRepository.deleteAllByPostId(post.get().getId());
        postRepository.delete(post.get());
        return "redirect:/";
    }
}
