package com.capstone.be.post.api.dto.res.post;

public record PostDeleteResponse(
        Long postId
) {
    public static PostDeleteResponse from(Long postId) {
        return new PostDeleteResponse(postId);
    }
}