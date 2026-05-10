package com.capstone.be.post.api.dto.res.post;

import com.capstone.be.post.entity.Post;

public record PostLikeResponse(
        Long postId,
        Boolean liked,
        Integer likeCount
) {
    public static PostLikeResponse of(Post post, Boolean liked) {
        return new PostLikeResponse(
                post.getId(),
                liked,
                post.getLikes()
        );
    }
}