package com.capstone.be.project.application.dto.command;

public record DeleteApplicationCommand (
        Long projectId,
        Long applicationId,
        Long userId
){
    public static DeleteApplicationCommand of (Long projectId, Long applicationId, Long userId) {
        return new DeleteApplicationCommand(projectId, applicationId, userId);
    }
}
