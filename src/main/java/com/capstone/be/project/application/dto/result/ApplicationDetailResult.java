package com.capstone.be.project.application.dto.result;

import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationDetailResult(

    Long applicationId,

    Long userId,

    String motivation,

    Part part,

    LocalDateTime createdDate,

    ProjectApplicationStatus status


){
        public static ApplicationDetailResult from(Application application, Long userId) {
            return new ApplicationDetailResult(
                    application.getId(),
                    userId,
                    application.getMotivation(),
                    application.getPart(),
                    application.getCreatedAt(),
                    application.getStatus()
            );
        }
}
