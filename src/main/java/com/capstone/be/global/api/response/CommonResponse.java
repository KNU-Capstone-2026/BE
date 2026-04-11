package com.capstone.be.global.api.response;


import com.capstone.be.global.api.error.ErrorDetail;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;
import java.util.List;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"success", "code", "message", "data", "errors", "timestamp"})
public record CommonResponse<T>(

        boolean success,
        String code,
        String message,
        T data,
        List<ErrorDetail> errors,
        LocalDateTime timestamp
) {

    public static <T> CommonResponse<T> onSuccess(T data) {
        return new CommonResponse<>(true, null, null, data, null, LocalDateTime.now());
    }

    public static <T> CommonResponse<T> onFailure(String message, String code) {
        return new CommonResponse<>(false, code, message, null, null, LocalDateTime.now());
    }

    public static <T> CommonResponse<T> onFailure(String message, String code, List<ErrorDetail> errors) {
        return new CommonResponse<>(false, code, message, null, errors, LocalDateTime.now());
    }
}
