package com.capstone.be.project.application.dto.command;

import org.springframework.data.domain.Pageable;

public record GetAllApplicationCommand (
        Long projectId,
        Long userId,
        Pageable pageable
){
    public static GetAllApplicationCommand of (Long projectId, Long userId, Pageable pageable) {
        return new GetAllApplicationCommand(projectId, userId, pageable);
    }
}
