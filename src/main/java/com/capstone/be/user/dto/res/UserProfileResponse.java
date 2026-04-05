package com.capstone.be.user.dto.res;

import com.capstone.be.user.enums.Part;

import java.time.LocalDate;

public record UserProfileResponse(

        Long userId,
        String nickName,
        String description,
        String email,
        Part part
//        LocalDate createAt

){
}
