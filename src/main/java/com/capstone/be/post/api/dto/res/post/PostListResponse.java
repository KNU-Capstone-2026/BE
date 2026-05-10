package com.capstone.be.post.api.dto.res.post;

import java.time.LocalDateTime;
import java.util.List;

public record PostListResponse(
        Long postId,
        String title,
        String contentPreview,
        String writer,
        List<String> tags,
        Integer likeCount,
        Integer commentCount,
        LocalDateTime createdAt
) {}