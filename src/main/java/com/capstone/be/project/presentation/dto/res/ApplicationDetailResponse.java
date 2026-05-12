package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.application.dto.result.ApplicationDetailResult;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationDetailResponse (

        Long applicationId,

        Long userId,

        String motivation,

        Part part,

        LocalDateTime createdDate,

        ProjectApplicationStatus status


){
    public static ApplicationDetailResponse from(ApplicationDetailResult result) {
        return new ApplicationDetailResponse(
                result.applicationId(),
                result.userId(),
                result.motivation(),
                result.part(),
                result.createdDate(),
                result.status()
        );
    }
}
