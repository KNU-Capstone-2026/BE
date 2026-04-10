package com.capstone.be.user.dto.res;

import java.util.List;

public record FollowListResponse(

        Long userId,
        String type,
        Integer count,
        List<FollowUserResponse> users

) {}
