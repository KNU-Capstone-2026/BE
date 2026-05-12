package com.capstone.be.project.application.dto.result;

import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationResult(

        Long applicationId,

        String nickName,

        Part part,

        LocalDateTime createdDate,

        ProjectApplicationStatus status

) {
    public static ApplicationResult from(
            Application application
    ) {
        return new ApplicationResult(
                application.getId(),
                application.getUser().getNickName(),
                application.getPart(),
                LocalDateTime.now().withNano(0),
                application.getStatus()
        );
    }
}
