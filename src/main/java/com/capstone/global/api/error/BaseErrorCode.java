package com.capstone.global.api.error;

import org.springframework.http.HttpStatus;

public interface BaseErrorCode {
    HttpStatus getStatus();
    int getCode();
    String getMessage();
}
