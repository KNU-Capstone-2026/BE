package com.capstone.be.user.application;

import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.domain.entity.Follower;
import com.capstone.be.user.domain.entity.User;
import com.capstone.be.user.infrastructure.FollowerRepository;
import com.capstone.be.user.infrastructure.UserJpaRepository;
import com.capstone.be.user.presentation.dto.res.FollowListResponse;
import com.capstone.be.user.presentation.dto.res.FollowResponse;
import com.capstone.be.user.presentation.dto.res.FollowUserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FollowService {

    private static final String FOLLOWING_TYPE = "followings";
    private static final String FOLLOWER_TYPE = "followers";

    private final UserJpaRepository userRepository;
    private final FollowerRepository followerRepository;

    @Transactional
    public FollowResponse follow(Long followerId, Long followingId) {
        validateSelfFollow(followerId, followingId);

        User follower = getUserOrThrow(followerId);
        User following = getUserOrThrow(followingId);

        if (followerRepository.existsByFollowerAndFollowing(follower, following)) {
            throw new BusinessException(GeneralErrorCode.INVALID_STATE);
        }

        followerRepository.save(Follower.builder()
                .follower(follower)
                .following(following)
                .build());

        follower.increaseFollowingCount();
        following.increaseFollowersCount();

        return new FollowResponse(
                follower.getId(),
                following.getId(),
                true,
                "해당 유저 팔로우에 성공했습니다."
        );
    }

    @Transactional
    public FollowResponse unfollow(Long followerId, Long followingId) {
        validateSelfFollow(followerId, followingId);

        User follower = getUserOrThrow(followerId);
        User following = getUserOrThrow(followingId);

        Follower relation = followerRepository.findByFollowerAndFollowing(follower, following)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.NOT_FOUND));

        followerRepository.delete(relation);

        follower.decreaseFollowingCount();
        following.decreaseFollowersCount();

        return new FollowResponse(
                follower.getId(),
                following.getId(),
                false,
                "해당 유저 언팔로우에 성공했습니다."
        );
    }

    public FollowListResponse getFollowings(Long userId) {
        
        getUserOrThrow(userId);

        List<FollowUserResponse> users = 
        followerRepository.findAllByFollowerId(userId).stream()
                .map(follower -> follower.getFollowing())
                .map(user -> toFollowUserResponse(user))
                .toList();

        return new FollowListResponse(userId, FOLLOWING_TYPE, users.size(), users);
    }

    public FollowListResponse getFollowers(Long userId) {

        getUserOrThrow(userId);

        List<FollowUserResponse> users = 
        followerRepository.findAllByFollowingId(userId).stream()
                .map(follower -> follower.getFollower())
                .map(user -> toFollowUserResponse(user))
                .toList();

        return new FollowListResponse(userId, FOLLOWER_TYPE, users.size(), users);
    }

    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.BAD_REQUEST));
    }

    private FollowUserResponse toFollowUserResponse(User user) {
        return new FollowUserResponse(user.getId(), user.getNickName(), user.getPart());
    }

    private void validateSelfFollow(Long followerId, Long followingId) {
        if (followerId.equals(followingId)) {
            throw new BusinessException(GeneralErrorCode.BAD_REQUEST);
        }
    }
}
