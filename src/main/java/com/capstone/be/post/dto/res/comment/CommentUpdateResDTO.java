package com.capstone.be.post.dto.res.comment;

import java.time.LocalDateTime;

public record CommentUpdateResDTO(
        Long commentId,
        Long postId,
        String content,
        String type,
        LocalDateTime updatedAt
) {}