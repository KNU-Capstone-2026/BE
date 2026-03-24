package com.capstone.be.test.exception;


import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum TestErrorCode implements BaseErrorCode {

    GENERAL_EXCEPTION(
            HttpStatus.BAD_REQUEST,
            400,
            "이거는 테스트");

    private final HttpStatus status;
    private final int code;
    private final String message;

}
