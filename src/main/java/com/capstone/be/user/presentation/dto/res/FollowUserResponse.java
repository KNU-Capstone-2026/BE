package com.capstone.be.user.dto.res;

import com.capstone.be.user.enums.Part;

public record FollowUserResponse(

        Long userId,
        String nickname,
        Part part

) {}
