package site.studybuddy.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.studybuddy.web.model.PostLike;
import site.studybuddy.web.model.Student;

import java.util.List;
import java.util.Set;

public interface LikeRepository extends JpaRepository<PostLike, Long> {
    boolean existsByPostIdAndAddedById(Long postId, Long studentId);
    void deleteByPostIdAndAddedById(Long postId, Long studentId);
    Set<PostLike> findByPostId(Long postId);
    void deleteAllByPostId(Long postId);
}
