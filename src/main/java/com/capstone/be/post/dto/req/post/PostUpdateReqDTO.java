package com.capstone.be.post.dto.req.post;

public record PostUpdateReqDTO(
    String title,
    String content,
    String category
){}