package com.capstone.be.user.presentation;

import com.capstone.be.user.application.UserCommandService;
import com.capstone.be.user.application.UserQueryService;
import com.capstone.be.user.application.dto.command.UserProfileCommand;
import com.capstone.be.user.presentation.dto.req.UserProfileRequest;
import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.user.presentation.dto.res.UserProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserQueryService userQueryService;
    private final UserCommandService userCommandService;

    @GetMapping("/me")
    public ResponseEntity<CommonResponse<UserProfileResponse>> getMyProfile(
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                UserProfileResponse.from(
                        userQueryService.getUserProfile(userId)
                )));
    }

    @PatchMapping("/me")
    public ResponseEntity<CommonResponse<UserProfileResponse>> updateMyProfile(
            @RequestBody UserProfileRequest request,
            @AuthenticationPrincipal Long userId
            ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                UserProfileResponse.from(
                        userCommandService.updateMyProfile(
                                UserProfileCommand.from(request, userId)
                        )
                )));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<CommonResponse<UserProfileResponse>> getUserProfile(
            @PathVariable("userId") Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                UserProfileResponse.from(
                        userQueryService.getUserProfile(userId)
                )));
    }
}

