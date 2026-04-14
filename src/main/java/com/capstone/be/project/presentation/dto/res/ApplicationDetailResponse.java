package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationDetailResponse (

        Long applicationId,

        String nickName,

        String motivation,

        Part part,

        LocalDateTime createdDate,

        ProjectApplicationStatus status


){
}
