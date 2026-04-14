package com.capstone.be.post.api.dto.req.post;

public record PostCreateRequest(
        Long writerId,
        String title,
        String content,
        String category
){}