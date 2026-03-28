package com.capstone.be.post.dto.res.post;

public record PostLikeResDTO(
        Long postId,
        Boolean liked,
        Integer likeCount
) {}