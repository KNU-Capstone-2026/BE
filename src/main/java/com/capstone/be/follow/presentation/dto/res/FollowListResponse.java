package com.capstone.be.follow.presentation.dto.res;

import java.util.List;

public record FollowListResponse(

        Long userId,
        String type,
        Integer count,
        List<FollowUserResponse> users

) {}
