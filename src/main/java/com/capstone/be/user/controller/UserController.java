package com.capstone.be.user.controller;

import com.capstone.be.user.enums.Part;
import com.capstone.global.api.response.CommonResponse;
import com.capstone.be.user.dto.res.MyProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    @GetMapping("/me")
    public ResponseEntity<CommonResponse<MyProfileResponse>> getMyProfile() {
        return ResponseEntity.ok(CommonResponse.onSuccess(new MyProfileResponse(
                0,
                "홍길동",
                "스프링 부트 개발자 홍길동입니다.",
                "abcd123@gmail.com",
                Part.BACKEND,
                LocalDate.now()
        )));
    }

    @PatchMapping("/me")
    public ResponseEntity<CommonResponse<MyProfileResponse>> changeMyProfile() {
        return ResponseEntity.ok(CommonResponse.onSuccess(new MyProfileResponse(
                0,
                "홍길동",
                "타입스크립트 개발자 홍길동입니다.",
                "abcd123@gmail.com",
                Part.FRONTEND,
                LocalDate.now()
        )));
    }

}

