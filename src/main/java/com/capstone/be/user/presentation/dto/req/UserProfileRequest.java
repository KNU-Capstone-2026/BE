package com.capstone.be.user.presentation.dto.req;


public record UserProfileRequest (

        String nickName,
        String description,
        String email,
        String part

){
}
