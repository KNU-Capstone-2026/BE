package com.capstone.be.project.api.dto.req;

import com.capstone.be.user.enums.Part;

public record ApplicationRequest(

        String motivation,

        Part part

){
}
