package com.capstone.be.user.application.dto.command;

import com.capstone.be.user.domain.enums.Part;
import com.capstone.be.user.presentation.dto.req.UserProfileRequest;

public record UserProfileCommand(
        String nickName,
        String description,
        String email,
        Part part
) {
    public static UserProfileCommand from(
            UserProfileRequest request
    ) {
        return new UserProfileCommand(
                request.nickName(),
                request.description(),
                request.email(),
                Part.of(request.part())
        );
    }
}
