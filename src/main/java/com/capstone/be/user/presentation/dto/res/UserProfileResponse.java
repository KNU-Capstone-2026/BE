package com.capstone.be.user.presentation.dto.res;

import com.capstone.be.user.domain.enums.Part;

public record UserProfileResponse(

        Long userId,
        String nickName,
        String description,
        String email,
        Part part
//        LocalDate createAt

){
}
