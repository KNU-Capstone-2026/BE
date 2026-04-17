package com.capstone.be.user.presentation.dto.res;

import com.capstone.be.user.application.dto.result.UserProfileResult;
import com.capstone.be.user.domain.entity.User;
import com.capstone.be.user.domain.enums.Part;

public record UserProfileResponse(

        Long userId,
        String nickName,
        String description,
        String email,
        String part
//        LocalDate createAt

){
    public static UserProfileResponse from(UserProfileResult result) {
        return new UserProfileResponse(
                result.userId(),
                result.nickName(),
                result.description(),
                result.email(),
                result.part().name()
        );
    }
}
