package site.studybuddy.web.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "`Post`")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(nullable = false, length = 2000)
    private String body;

    @ManyToOne
    @JoinColumn(name = "CategoryName", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "Creator", nullable = false)
    private Student creator;

    // Self-referencing relationship for Comments/Replies
    @ManyToOne
    @JoinColumn(name = "ParentId")
    private Post parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private List<Post> replies;
}