package site.studybuddy.web.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @Column(name = "Email", unique = true, nullable = false)
    private String email;

    @Column(name = "Username", unique = true, nullable = false)
    private String username;

    @Column(name = "Password", nullable = false)
    private String password;

    @Column(name = "RegistrationDate")
    private LocalDate registrationDate;

    @Column(name = "IsVerified")
    private boolean isVerified;

    @Column(name = "Biography", length = 500)
    private String biography;

    @Column(name = "ProfilePicUrl", length = 1000)
    private String profilePicUrl;

    @OneToMany(mappedBy = "creator")
    private Set<Post> createdPosts;

    @OneToMany(mappedBy = "addedBy")
    private Set<PostLike> likes;
}