package com.capstone.be.follow.presentation.dto.res;

public record FollowResponse(

        Long followerId,
        Long followingId,
        Boolean isFollowing,
        String message

) {}
