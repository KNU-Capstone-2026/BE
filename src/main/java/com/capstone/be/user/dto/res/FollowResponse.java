package com.capstone.be.user.dto.res;

public record FollowResponse(

        Long followerId,
        Long followingId,
        Boolean isFollowing,
        String message

) {}
