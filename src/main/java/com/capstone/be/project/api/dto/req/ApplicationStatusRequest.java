package com.capstone.be.project.api.dto.req;

import com.capstone.be.project.enums.ProjectApplicationStatus;

public record ApplicationStatusRequest(
        ProjectApplicationStatus status
) {
}
