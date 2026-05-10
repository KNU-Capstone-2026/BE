package com.capstone.be.post.api.dto.res.comment;

import java.time.LocalDateTime;

public record CommentCreateResponse(
        Long commentId,
        Long postId,
        String content,
        String type,
        String writer,
        LocalDateTime createdAt
) {}