package com.capstone.be.post.api.dto.res.comment;

import java.time.LocalDateTime;

public record CommentUpdateResponse(
        Long commentId,
        Long postId,
        String content,
        String type,
        LocalDateTime updatedAt
) {}