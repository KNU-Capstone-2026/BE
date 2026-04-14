package com.capstone.be.post.api.dto.res.post;

import java.time.LocalDateTime;

public record PostListResponse(
        Long postId,
        String title,
        String contentPreview,
        String writer,
        String category,
        Integer likeCount,
        Integer commentCount,
        LocalDateTime createdAt
) {}