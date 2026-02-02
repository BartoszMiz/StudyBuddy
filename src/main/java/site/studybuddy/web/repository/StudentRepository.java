package site.studybuddy.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.studybuddy.web.model.Student;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    Optional<Student> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}