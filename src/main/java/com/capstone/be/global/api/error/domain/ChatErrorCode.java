package com.capstone.be.global.api.error.domain;

import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ChatErrorCode implements BaseErrorCode {

    INVALID_CHAT_ROOM_REQUEST(
            HttpStatus.BAD_REQUEST,
            "C400_0",
            "채팅방 생성 요청이 올바르지 않습니다."
    ),

    INVALID_CHAT_MESSAGE_REQUEST(
            HttpStatus.BAD_REQUEST,
            "C400_1",
            "채팅 메시지 요청이 올바르지 않습니다."
    ),

    INVALID_CHAT_READ_REQUEST(
            HttpStatus.BAD_REQUEST,
            "C400_2",
            "채팅 읽음 요청이 올바르지 않습니다."
    ),

    NOT_FOUND_CHAT_ROOM(
            HttpStatus.NOT_FOUND,
            "C404_0",
            "채팅방을 찾을 수 없습니다."
    ),

    NOT_FOUND_CHAT_MESSAGE(
            HttpStatus.NOT_FOUND,
            "C404_1",
            "채팅 메시지를 찾을 수 없습니다."
    ),

    NOT_FOUND_CHAT_USER(
            HttpStatus.NOT_FOUND,
            "C404_2",
            "채팅 사용자를 찾을 수 없습니다."
    ),

    NOT_FOUND_CHAT_ROOM_USER(
            HttpStatus.NOT_FOUND,
            "C404_3",
            "채팅방 참여 정보를 찾을 수 없습니다."
    ),

    FORBIDDEN_CHAT_ROOM(
            HttpStatus.FORBIDDEN,
            "C403_0",
            "채팅방 접근 권한이 없습니다."
    );

    private final HttpStatus status;
    private final String code;
    private final String message;
}
