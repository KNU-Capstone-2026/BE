package com.capstone.be.global.api.error.domain;

import com.capstone.be.global.api.error.BaseErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum PostErrorCode implements BaseErrorCode {

    NOT_FOUND_POST(HttpStatus.NOT_FOUND, "POST404_1", "게시글을 찾을 수 없습니다."),
    NOT_POST_OWNER(HttpStatus.FORBIDDEN, "POST403_1", "게시글 작성자만 수정/삭제할 수 있습니다."),
    ALREADY_LIKED_POST(HttpStatus.BAD_REQUEST, "POST400_1", "이미 좋아요를 누른 게시글입니다."),
    NOT_LIKED_POST(HttpStatus.BAD_REQUEST, "POST400_2", "좋아요를 누른 게시글이 아닙니다."),

    INVALID_TAG(HttpStatus.BAD_REQUEST, "POST400_3", "유효하지 않은 태그입니다."),

    NOT_FOUND_COMMENT(HttpStatus.NOT_FOUND, "COMMENT404_1", "댓글을 찾을 수 없습니다."),
    NOT_COMMENT_OWNER(HttpStatus.FORBIDDEN, "COMMENT403_1", "댓글 작성자만 수정/삭제할 수 있습니다.");


    private final HttpStatus status;
    private final String code;
    private final String message;
}