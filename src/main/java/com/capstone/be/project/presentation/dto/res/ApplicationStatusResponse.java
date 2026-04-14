package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;

import java.time.LocalDateTime;

public record ApplicationStatusResponse (

        Long userId,

        Part part,

        ProjectApplicationStatus status,

        LocalDateTime updateAt

){ }
