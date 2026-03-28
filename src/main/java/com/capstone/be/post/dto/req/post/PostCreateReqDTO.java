package com.capstone.be.post.dto.req.post;

public record PostCreateReqDTO(
        Long writerId,
        String title,
        String content,
        String category
){}