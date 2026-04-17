package com.capstone.be.chat.domain;

import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ChatErrorCode implements BaseErrorCode {

    NOT_FOUND_CHAT_ROOM(
            HttpStatus.NOT_FOUND,
            "C404_0",
            "해당 채팅방을 찾을 수 없습니다."
    ),

    NOT_FOUND_MESSAGE(
            HttpStatus.NOT_FOUND,
            "C404_1",
            "해당 메시지를 찾을 수 없습니다."
    ),

    INVALID_CHAT_ROOM_TYPE(
            HttpStatus.BAD_REQUEST,
            "C400_0",
            "채팅방 타입이 올바르지 않습니다."
    ),

    INVALID_CHAT_ROOM_PARTICIPANTS(
            HttpStatus.BAD_REQUEST,
            "C400_1",
            "채팅방 참여자 구성이 올바르지 않습니다."
    ),

    FORBIDDEN_CHAT_ROOM(
            HttpStatus.FORBIDDEN,
            "C403_0",
            "해당 채팅방에 접근할 수 없습니다."
    );

    private final HttpStatus status;
    private final String code;
    private final String message;
}
