package com.capstone.be.project.application.dto.command;

import com.capstone.be.project.presentation.dto.req.ApplicationRequest;

public record UpdateApplicationCommand (
        Long projectId,
        Long applicationId,
        ApplicationRequest request,
        Long userId
){
    public static UpdateApplicationCommand of(
            Long projectId, Long applicationId, ApplicationRequest applicationRequest, Long userId
    ) {
        return new UpdateApplicationCommand(
                projectId, applicationId, applicationRequest, userId
        );
    }
}
