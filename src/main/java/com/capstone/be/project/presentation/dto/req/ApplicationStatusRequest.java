package com.capstone.be.project.presentation.dto.req;

import com.capstone.be.project.domain.enums.ProjectApplicationStatus;


public record ApplicationStatusRequest(
        ProjectApplicationStatus status
) {
}
