package com.capstone.be.user.dto.res;

import com.capstone.be.user.enums.Part;

import java.time.LocalDate;

public record MyProfileResponse(

        int userId,
        String nickName,
        String description,
        String email,
        Part part,
        LocalDate createAt

){
}
