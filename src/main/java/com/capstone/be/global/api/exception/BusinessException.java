package com.capstone.be.global.api.exception;


import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

    private final BaseErrorCode errorCode;

    public BusinessException(BaseErrorCode errorCode) {
        super(errorCode.getMessage(), null, false, false);
        this.errorCode = errorCode;
    }

    public BusinessException of(BaseErrorCode errorCode) {
        return new BusinessException(errorCode);
    }
}
