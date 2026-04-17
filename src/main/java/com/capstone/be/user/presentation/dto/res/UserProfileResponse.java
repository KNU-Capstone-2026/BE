package com.capstone.be.user.presentation.dto.res;

import com.capstone.be.user.domain.entity.User;
import com.capstone.be.user.domain.enums.Part;

public record UserProfileResponse(

        Long userId,
        String nickName,
        String description,
        String email,
        Part part
//        LocalDate createAt

){
    public static UserProfileResponse from(User user) {
        return new UserProfileResponse(
                user.getId(),
                user.getNickName(),
                user.getDescription(),
                user.getEmail(),
                user.getPart()
        );
    }
}
