package site.studybuddy.web.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
public class PostLikeId implements Serializable {
    @Column(name="student_id")
    private Long studentId;

    @Column(name="post_id")
    private Long postId;
}
