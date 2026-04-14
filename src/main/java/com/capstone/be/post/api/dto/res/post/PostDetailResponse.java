package com.capstone.be.post.api.dto.res.post;

import java.time.LocalDateTime;
import java.util.List;

public record PostDetailResponse(
        Long postId,
        String title,
        String content,
        String image,
        String code,
        Integer likeCount,
        Integer shareCount,
        Integer commentCount,
        Boolean liked,
        String writer,
        List<String> tags,
        List<String> comments,
        LocalDateTime createdAt
) {}