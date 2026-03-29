package com.capstone.be.post.dto.req.post;

public record PostUpdateRequest(
    String title,
    String content,
    String category
){}