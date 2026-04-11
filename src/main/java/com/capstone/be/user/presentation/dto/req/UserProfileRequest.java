package com.capstone.be.user.presentation.dto.req;

import com.capstone.be.user.domain.enums.Part;

public record UserProfileRequest (

        String nickName,
        String description,
        String email,
        Part part

){
}
