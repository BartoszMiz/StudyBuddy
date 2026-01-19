package site.studybuddy.web.service;

import site.studybuddy.web.model.Post;
import java.util.List;

public interface PostService {
    List<Post> getAllPosts();
    List<Post> getPostsByCategory(String categoryName);
    Post createPost(String title, String body, String categoryName, Long studentId);
    Post addComment(Long parentPostId, String body, Long studentId);
    Post getPostById(Long id);
}