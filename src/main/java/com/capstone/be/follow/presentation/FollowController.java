package com.capstone.be.follow.presentation;

import com.capstone.be.follow.application.FollowService;
import com.capstone.be.follow.presentation.dto.res.FollowListResponse;
import com.capstone.be.follow.presentation.dto.res.FollowResponse;
import com.capstone.be.global.api.response.CommonResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class FollowController {

    private final FollowService followService;

    @PostMapping("/{userId}/follow")
    public ResponseEntity<CommonResponse<FollowResponse>> followUser(
            @AuthenticationPrincipal Long loginUserId,
            @PathVariable("userId") Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                followService.follow(loginUserId, userId)
        ));
    }

    @DeleteMapping("/{userId}/follow")
    public ResponseEntity<CommonResponse<FollowResponse>> unfollowUser(
            @AuthenticationPrincipal Long loginUserId,
            @PathVariable("userId") Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                followService.unfollow(loginUserId, userId)
        ));
    }

    @GetMapping("/{userId}/follow/followings")
    public ResponseEntity<CommonResponse<FollowListResponse>> getFollowings(
            @PathVariable("userId") Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                followService.getFollowings(userId)
        ));
    }

    @GetMapping("/{userId}/follow/followers")
    public ResponseEntity<CommonResponse<FollowListResponse>> getFollowers(
            @PathVariable("userId") Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                followService.getFollowers(userId)
        ));
    }
}
