package com.capstone.be.project.presentation.dto.req;

import com.capstone.be.user.domain.enums.Part;

public record ApplicationRequest(

        String motivation,

        Part part

){
}
