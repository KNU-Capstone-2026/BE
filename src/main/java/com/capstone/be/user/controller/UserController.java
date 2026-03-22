package com.capstone.be.user.controller;

import com.capstone.global.api.response.CommonResponse;
import com.capstone.be.user.dto.res.MyProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    @GetMapping("/me")
    public ResponseEntity<CommonResponse<MyProfileResponse>> getMyProfile() {
        return ResponseEntity.ok(CommonResponse.onSuccess(new MyProfileResponse()));
    }

}

