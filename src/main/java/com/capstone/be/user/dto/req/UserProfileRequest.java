package com.capstone.be.user.dto.req;

import com.capstone.be.user.enums.Part;

public record UserProfileRequest (

        String nickName,
        String description,
        String email,
        Part part

){
}
