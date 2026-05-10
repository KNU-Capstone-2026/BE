package com.capstone.be.post.api.dto.res.post;

import com.capstone.be.post.entity.Post;

public record PostCreateResponse(
        Long postId
) {
    public static PostCreateResponse from(Long postId) {
        return new PostCreateResponse(postId);
    }
}