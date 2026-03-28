package com.capstone.be.post.dto.res.post;

public record PostShareResDTO(
        Long postId,
        Long chatRoomId,
        Boolean shared
) {}