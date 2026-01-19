package site.studybuddy.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.studybuddy.web.model.Category;
import site.studybuddy.web.model.Post;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByParentIsNullOrderByIdDesc();
    List<Post> findByCategoryAndParentIsNull(Category category);
    List<Post> findByParentId(Long parentId);
    List<Post> findByCreatorId(Long creatorId);
}