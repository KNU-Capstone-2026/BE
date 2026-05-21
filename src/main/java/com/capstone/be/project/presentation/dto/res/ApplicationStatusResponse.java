package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.application.dto.result.ApplicationStatusResult;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationStatusResponse (

        Long userId,

        Part part,

        ProjectApplicationStatus status,

        LocalDateTime updateAt

){
    public static ApplicationStatusResponse from (
            ApplicationStatusResult result
    ) {
        return new ApplicationStatusResponse(
                result.userId(),
                result.part(),
                result.status(),
                result.updateAt()
        );
    }
}
