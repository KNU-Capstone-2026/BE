package com.capstone.be.project.application.dto.command;

public record GetApplicationCommand(
    Long projectId,
    Long applicationId,
    Long userId
){
        public static GetApplicationCommand of (Long projectId, Long applicationId, Long userId) {
            return new GetApplicationCommand(projectId, applicationId, userId);
        }
}
