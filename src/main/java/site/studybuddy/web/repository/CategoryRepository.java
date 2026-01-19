package site.studybuddy.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.studybuddy.web.model.Category;

public interface CategoryRepository extends JpaRepository<Category, String> {

}