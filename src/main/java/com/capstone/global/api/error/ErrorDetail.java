package com.capstone.global.api.error;

public record ErrorDetail(
        String field,
        String reason
) {
}
