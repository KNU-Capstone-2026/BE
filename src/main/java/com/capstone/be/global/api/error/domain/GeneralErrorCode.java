package com.capstone.be.global.api.error.domain;

import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum GeneralErrorCode implements BaseErrorCode {

    // ===========================
    // 400 Bad Request 계열
    // ===========================

    BAD_REQUEST(
            HttpStatus.BAD_REQUEST,
            "G400_0",
            "잘못된 요청입니다."
    ),

    INVALID_INPUT_VALUE(
            HttpStatus.BAD_REQUEST,
            "G400_1",
            "입력값이 올바르지 않습니다."
    ),

    INVALID_TYPE_VALUE(
            HttpStatus.BAD_REQUEST,
            "G400_2",
            "요청 값의 타입이 올바르지 않습니다."
    ),

    MISSING_PARAMETER(
            HttpStatus.BAD_REQUEST,
            "G400_3",
            "필수 요청 파라미터가 누락되었습니다."
    ),

    INVALID_STATE(
            HttpStatus.BAD_REQUEST,
            "G400_4",
            "요청이 처리될 수 없는 상태입니다."
    ),

    MESSAGE_NOT_READABLE(
            HttpStatus.BAD_REQUEST,
            "G400_5",
            "요청 본문(JSON)을 읽을 수 없습니다."
    ),

    // ===========================
    // 401 / 403 인증·인가
    // ===========================

    UNAUTHORIZED(
            HttpStatus.UNAUTHORIZED,
            "G401_0",
            "인증이 필요합니다."
    ),

    FORBIDDEN(
            HttpStatus.FORBIDDEN,
            "G403_0",
            "접근 권한이 없습니다."
    ),

    // ===========================
    // 404 Not Found
    // ===========================

    NOT_FOUND(
            HttpStatus.NOT_FOUND,
            "G404_0",
            "요청한 리소스를 찾을 수 없습니다."
    ),

    NO_HANDLER_FOUND(
            HttpStatus.NOT_FOUND,
            "G_404_1",
            "요청한 경로를 찾을 수 없습니다."
    ),

    // ===========================
    // 405 Method Not Allowed
    // ===========================

    METHOD_NOT_ALLOWED(
            HttpStatus.METHOD_NOT_ALLOWED,
            "G405_0",
            "허용되지 않은 HTTP 메소드입니다."
    ),

    // ===========================
    // 406 Not Acceptable
    // ===========================

    NOT_ACCEPTABLE(
            HttpStatus.NOT_ACCEPTABLE,
            "G_406_0",
            "요청한 응답 미디어 타입을 지원하지 않습니다."
    ),

    // ===========================
    // 415 Unsupported Media Type
    // ===========================

    UNSUPPORTED_MEDIA_TYPE(
            HttpStatus.UNSUPPORTED_MEDIA_TYPE,
            "G415_0",
            "지원하지 않는 미디어 타입입니다."
    ),

    // ===========================
    // 500 Server Error 계열
    // ===========================

    INTERNAL_SERVER_ERROR(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "G500_0",
            "예기치 않은 서버 오류가 발생했습니다."
    ),

    MESSAGE_NOT_WRITABLE(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "G500_1",
            "응답 본문을 생성할 수 없습니다."
    ),

    DATA_ACCESS_ERROR(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "G500_2",
            "데이터 처리 중 오류가 발생했습니다."
    ),

    NOT_IMPLEMENTED(
            HttpStatus.NOT_IMPLEMENTED,
            "G501_0",
            "요청하신 기능은 아직 구현되지 않았습니다."
    );

    private final HttpStatus status;
    private final String code;     // 내부 에러 코드 [첫 글자 : 도메인 첫 스펠링][ 2~4 글자 : 오류코드 ][나머지 : 오류 구분 번호]
    private final String message;  // 사용자 노출 메시지
}
