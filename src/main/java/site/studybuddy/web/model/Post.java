package site.studybuddy.web.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 3, max = 100)
    private String title;

    @Column(nullable = false, length = 2000)
    @Size(max = 2000)
    private String body;

    @ManyToOne
    @JoinColumn(name = "CategoryName", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "Creator", nullable = false)
    private Student creator;

    @ManyToOne
    @JoinColumn(name = "ParentId")
    private Post parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private Set<Post> replies;

    @OneToMany(mappedBy = "post")
    private Set<PostLike> likes;
}