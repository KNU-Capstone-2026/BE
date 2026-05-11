package com.capstone.be.post.api.dto.res.post;

import com.capstone.be.post.entity.Post;

public record PostUpdateResponse(
        Long postId
) {
    public static PostUpdateResponse from(Post post) {
        return new PostUpdateResponse(post.getId());
    }
}