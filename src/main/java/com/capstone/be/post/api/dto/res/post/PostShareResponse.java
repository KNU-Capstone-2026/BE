package com.capstone.be.post.api.dto.res.post;

public record PostShareResponse(
        Long postId,
        Long chatRoomId,
        Boolean shared
) {}