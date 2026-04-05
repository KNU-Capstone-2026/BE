package com.capstone.be.user.api;

import com.capstone.be.user.application.UserService;
import com.capstone.be.user.enums.Part;
import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.user.dto.res.UserProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<CommonResponse<UserProfileResponse>> getMyProfile(
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
            userService.getUserProfile(userId)
        ));
    }

    @PatchMapping("/me")
    public ResponseEntity<CommonResponse<UserProfileResponse>> changeMyProfile() {
        return ResponseEntity.ok(CommonResponse.onSuccess(new UserProfileResponse(
                0L,
                "HGD",
                "타입스크립트 개발자 홍길동입니다.",
                "abcd123@gmail.com",
                Part.FRONTEND
//                LocalDate.now()
        )));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<CommonResponse<UserProfileResponse>> getUserProfile(
            @PathVariable("userId") Long userId) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                userService.getUserProfile(userId)
        ));
    }
}

