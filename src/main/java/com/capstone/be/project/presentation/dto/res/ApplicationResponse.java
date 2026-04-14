package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationResponse(

        Long applicationId,

        String nickName,

        Part part,

        LocalDateTime createdDate,

        ProjectApplicationStatus status

)
{
}
