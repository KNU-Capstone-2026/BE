package com.capstone.be.project.api.dto.res;

import com.capstone.be.project.enums.ProjectApplicationStatus;
import com.capstone.be.user.enums.Part;

import java.time.LocalDateTime;

public record ApplicationStatusResponse (

        Long userId,

        Part part,

        LocalDateTime localDateTime,

        ProjectApplicationStatus status

){ }
