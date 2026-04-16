package com.capstone.be.global.api.error.domain;

import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.api.ErrorCode;
import org.springframework.http.HttpStatus;


@Getter
@RequiredArgsConstructor
public enum ProjectErrorCode implements BaseErrorCode {


        ALREADY_EXIST_PROJECT_USER(
                HttpStatus.BAD_REQUEST,
                "P400_0",
                "해당 유저는 이미 해당 프로젝트에 존재합니다."
        ),
        INVALID_CREATOR(
                HttpStatus.FORBIDDEN,
                "P403_0",
                "해당 유저는 프로젝트 관리자가 아닙니다."
        ),

        NOT_FOUND_PROJECT(
            HttpStatus.NOT_FOUND,
                "P404_0",
                "해당 프로젝트를 찾을 수 없습니다."
        );



        private final HttpStatus status;
        private final String code;     // 내부 에러 코드 [첫 글자 : 도메인][ 2~4 글자 : 오류코드 ][나머지 : 오류 구분 번호]
        private final String message;  // 사용자 노출 메시지


}
