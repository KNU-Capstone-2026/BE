package com.capstone.be.global.api.error.domain;

import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;


@Getter
@RequiredArgsConstructor
public enum ApplicationErrorCode implements BaseErrorCode {


    ALREADY_EXIST_APPLICATION(
            HttpStatus.BAD_REQUEST,
            "P400_0",
            "이미 해당 프로젝트에 작성한 신청서가 존재합니다."
    ),
    ALREADY_PROCESS_APPLICATION(
            HttpStatus.BAD_REQUEST,
            "P400_1",
            "이미 처리된 신청서입니다."
    ),
    FORBIDDEN_APPLICATION_USER(
            HttpStatus.FORBIDDEN,
            "G403_0",
            "해당 신청서에 접근 권한이 없는 유저입니다."
    ),
    NOT_FOUND_APPLICATION(
            HttpStatus.NOT_FOUND,
            "A404_0",
            "해당 신청서를 찾을 수 없습니다."
    );


    private final HttpStatus status;
    private final String code;     // 내부 에러 코드 [첫 글자 : 도메인][ 2~4 글자 : 오류코드 ][나머지 : 오류 구분 번호]
    private final String message;  // 사용자 노출 메시지


}
