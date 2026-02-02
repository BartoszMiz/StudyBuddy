package site.studybuddy.web.dtos;

import site.studybuddy.web.model.Post;

public record PostViewDto(Post post, boolean wasLiked) {}
