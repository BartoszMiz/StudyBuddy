package site.studybuddy.web.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class VerificationToken {
    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false, unique = true)
    private String token;

    @ManyToOne
    private Student student;
    private LocalDateTime expiresAt;
    private LocalDateTime confirmedAt;

    protected VerificationToken() { }

    public VerificationToken(String token, Student student, LocalDateTime expiresAt)
    {
        this.token = token;
        this.student = student;
        this.expiresAt = expiresAt;
    }
}
