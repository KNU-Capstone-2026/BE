package com.capstone.be.post.dto.res.post;

import java.time.LocalDateTime;

public record PostListResDTO(
        Long postId,
        String title,
        String contentPreview,
        String writer,
        String category,
        Integer likeCount,
        Integer commentCount,
        LocalDateTime createdAt
) {}