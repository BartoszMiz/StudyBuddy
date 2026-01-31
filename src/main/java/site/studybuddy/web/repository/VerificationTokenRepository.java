package site.studybuddy.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.studybuddy.web.model.VerificationToken;

import java.util.Optional;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
    Optional<VerificationToken> findByToken(String token);
}
