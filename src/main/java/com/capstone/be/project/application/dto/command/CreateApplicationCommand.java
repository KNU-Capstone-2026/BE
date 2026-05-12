package com.capstone.be.project.application.dto.command;

import com.capstone.be.project.presentation.dto.req.ApplicationRequest;

public record CreateApplicationCommand (
        Long projectId,
        ApplicationRequest request,
        Long userId
        ){

        public static CreateApplicationCommand of(Long projectId, ApplicationRequest request, Long userId) {
                return new CreateApplicationCommand(
                        projectId,
                        request,
                        userId
                );
        }
}
