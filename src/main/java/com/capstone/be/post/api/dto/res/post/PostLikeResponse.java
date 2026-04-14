package com.capstone.be.post.api.dto.res.post;

public record PostLikeResponse(
        Long postId,
        Boolean liked,
        Integer likeCount
) {}