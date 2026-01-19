package site.studybuddy.web.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import site.studybuddy.web.model.Category;
import site.studybuddy.web.model.Post;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.repository.CategoryRepository;
import site.studybuddy.web.repository.PostRepository;
import site.studybuddy.web.repository.StudentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final StudentRepository studentRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public List<Post> getAllPosts() {
        return postRepository.findByParentIsNullOrderByIdDesc();
    }

    @Override
    public List<Post> getPostsByCategory(String categoryName) {
        Category cat = categoryRepository.findById(categoryName)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return postRepository.findByCategoryAndParentIsNull(cat);
    }

    @Override
    public Post createPost(String title, String body, String categoryName, Long studentId) {
        Student creator = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Category cat = categoryRepository.findById(categoryName)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Post post = Post.builder()
                .title(title)
                .body(body)
                .category(cat)
                .creator(creator)
                .build();
        return postRepository.save(post);
    }

    @Override
    public Post addComment(Long parentPostId, String body, Long studentId) {
        Post parent = postRepository.findById(parentPostId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        Student creator = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post comment = Post.builder()
                .body(body)
                .category(parent.getCategory())
                .parent(parent)
                .creator(creator)
                .build();
        return postRepository.save(comment);
    }

    @Override
    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }
}