package com.capstone.be.post.dto.req.post;

public record PostCreateRequest(
        Long writerId,
        String title,
        String content,
        String category
){}