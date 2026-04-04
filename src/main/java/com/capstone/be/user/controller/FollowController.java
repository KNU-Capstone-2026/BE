package com.capstone.be.user.controller;

import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.user.dto.res.FollowListResponse;
import com.capstone.be.user.dto.res.FollowResponse;
import com.capstone.be.user.dto.res.FollowUserResponse;
import com.capstone.be.user.enums.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class FollowController {

    @PostMapping("/{userId}/follow")
    public ResponseEntity<CommonResponse<FollowResponse>> followUser(
            @PathVariable("userId") Long userId) {
        return ResponseEntity.ok(CommonResponse.onSuccess(new FollowResponse(
                        1L,
                        userId,
                        true,
                        "해당 유저 팔로우에 성공했습니다."
                        
        )));
    }

    @DeleteMapping("/{userId}/follow")
    public ResponseEntity<CommonResponse<FollowResponse>> unfollowUser(
            @PathVariable("userId") Long userId) {
        return ResponseEntity.ok(CommonResponse.onSuccess(new FollowResponse(
                        1L,
                        userId,
                        false,
                        "해당 유저 언팔로우에 성공했습니다."
                
        )));
    }

    @GetMapping("/{userId}/follow/followings")
    public ResponseEntity<CommonResponse<FollowListResponse>> getFollowings(
            @PathVariable("userId") Long userId) {
        List<FollowUserResponse> followings = List.of(
                new FollowUserResponse(2L, "KRW", Part.DESIGN),
                new FollowUserResponse(3L, "KSH", Part.BACKEND)
        );

        return ResponseEntity.ok(CommonResponse.onSuccess(new FollowListResponse(
                        userId,
                        "followings",
                        followings.size(),
                        followings
        )));
    }

    @GetMapping("/{userId}/follow/followers")
    public ResponseEntity<CommonResponse<FollowListResponse>> getFollowers(
            @PathVariable("userId") Long userId) {
        List<FollowUserResponse> followers = List.of(
                new FollowUserResponse(4L, "PJY", Part.FRONTEND),
                new FollowUserResponse(5L, "LGH", Part.PM)
        );

        return ResponseEntity.ok(CommonResponse.onSuccess(
                new FollowListResponse(
                        userId,
                        "followers",
                        followers.size(),
                        followers
        )));
    }
}
