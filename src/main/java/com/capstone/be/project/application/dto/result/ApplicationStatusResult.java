package com.capstone.be.project.application.dto.result;

import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationStatusResult (
        Long userId,

        Part part,

        ProjectApplicationStatus status,

        LocalDateTime updateAt
){
    public static ApplicationStatusResult from (
            Application application
    ) {
        return new ApplicationStatusResult(
                application.getUser().getId(),
                application.getPart(),
                application.getStatus(),
                LocalDateTime.now()
        );
    }
}
