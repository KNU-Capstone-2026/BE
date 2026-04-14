package com.capstone.be.user.presentation.dto.res;

public record FollowResponse(

        Long followerId,
        Long followingId,
        Boolean isFollowing,
        String message

) {}
