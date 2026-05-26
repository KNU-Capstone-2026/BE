package com.capstone.be.global.api.exception;


import com.capstone.be.global.api.error.BaseErrorCode;
import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.response.CommonResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionAdvice {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<CommonResponse<Void>> handleException(
            HttpServletRequest request, BusinessException ex
    ) {

        String traceId = request.getHeader("X-Request-ID");
        BaseErrorCode code = ex.getErrorCode();

        // [traceId: abc-123] [BusinessException] uri=/api/members code= ... msg=...
        log.warn("[traceId: {}] [BusinessException] uri={} code={} msg={}",
                traceId, request.getRequestURI(), code.getCode(),ex.getMessage());

        CommonResponse<Void> response = CommonResponse.onFailure(
                code.getMessage(),
                code.getCode()
        );

        return ResponseEntity.status(code.getStatus()).body(response);
    }


    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<CommonResponse<Void>> handleNoResourceFoundException(
            HttpServletRequest request, NoResourceFoundException ex
    ) {
        String traceId = request.getHeader("X-Request-ID");
        String requestUri = request.getRequestURI();

        if ("/favicon.ico".equals(requestUri)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        BaseErrorCode code = GeneralErrorCode.NOT_FOUND;

        log.warn("[traceId: {}] [NoResourceFoundException] uri={} msg={}",
                traceId, requestUri, ex.getMessage());

        CommonResponse<Void> response = CommonResponse.onFailure(
                code.getMessage(),
                code.getCode()
        );

        return ResponseEntity.status(code.getStatus()).body(response);
    }


    // ---------------------------------- 이외 나머지 에러 ----------------------------------
    @ExceptionHandler(Exception.class)
    public ResponseEntity<CommonResponse<Void>> handleException(
            HttpServletRequest request, Exception ex
    ) {
        String traceId = request.getHeader("X-Request-ID");

        // [traceId: abc-123] [UnhandledException] uri=/api/members msg=...
        log.error("[traceId: {}] [UnhandledException] uri={} msg={}",
                traceId, request.getRequestURI(), ex.getMessage(), ex);

        BaseErrorCode code = GeneralErrorCode.INTERNAL_SERVER_ERROR;

        CommonResponse<Void> response = CommonResponse.onFailure(
                code.getMessage(),
                code.getCode()
        );

        return ResponseEntity.status(code.getStatus()).body(response);
    }
}
