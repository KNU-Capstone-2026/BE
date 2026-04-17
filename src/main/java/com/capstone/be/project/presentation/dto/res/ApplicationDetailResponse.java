package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.User;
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
    public static ApplicationDetailResponse from(Application application, Long userId) {
        return new ApplicationDetailResponse(
                application.getId(),
                userId,
                application.getMotivation(),
                application.getPart(),
                application.getCreatedAt(),
                application.getStatus()
        );
    }
}
