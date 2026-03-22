package com.capstone.be.global.api.error;

public record ErrorDetail(
        String field,
        String reason
) {
}
