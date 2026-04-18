package com.capstone.be.follow.presentation.dto.res;

import com.capstone.be.follow.domain.enums.Part;

public record FollowUserResponse(

        Long userId,
        String nickname,
        Part part

) {}
