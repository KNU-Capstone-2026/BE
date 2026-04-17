package com.capstone.be.user.application.dto.result;

import com.capstone.be.user.domain.entity.User;
import com.capstone.be.user.domain.enums.Part;

public record UserProfileResult(

        Long userId,
        String nickName,
        String description,
        String email,
        Part part
//        LocalDate createAt

){
    public static UserProfileResult from(User user) {
        return new UserProfileResult(
                user.getId(),
                user.getNickName(),
                user.getDescription(),
                user.getEmail(),
                user.getPart()
        );
    }
}
