package com.capstone.be.user.domain.enums;

import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.exception.BusinessException;

public enum Part {
    BACKEND,
    FRONTEND,
    DESIGN,
    PM;

    public static Part of(String part) {
        return switch (part) {
            case "BACKEND" -> BACKEND;
            case "FRONTEND" -> FRONTEND;
            case "DESIGN" -> DESIGN;
            case "PM" -> PM;
            default -> throw new BusinessException(GeneralErrorCode.INVALID_INPUT_VALUE);
        };
    }
}
