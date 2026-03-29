package com.capstone.be.post.dto.res.post;

public record PostLikeResponse(
        Long postId,
        Boolean liked,
        Integer likeCount
) {}