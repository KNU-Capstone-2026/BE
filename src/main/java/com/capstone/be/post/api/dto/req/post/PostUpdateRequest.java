package com.capstone.be.post.api.dto.req.post;

public record PostUpdateRequest(
    String title,
    String content,
    String category
){}