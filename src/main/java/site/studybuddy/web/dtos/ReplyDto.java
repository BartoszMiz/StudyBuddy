package site.studybuddy.web.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public record ReplyDto(long postId, String body) {}
