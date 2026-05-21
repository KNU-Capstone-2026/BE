package com.capstone.be.project.application.dto.command;

import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;

public record ApplicationStatusCommand (
        Long projectId,
        Long applicationId,
        ApplicationStatusRequest request,
        Long userId
){
    public static ApplicationStatusCommand of(
            Long projectId, Long applicationId, ApplicationStatusRequest request, Long userId
    ) {
        return new ApplicationStatusCommand(projectId, applicationId, request, userId);
    }
}
