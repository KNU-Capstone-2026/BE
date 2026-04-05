package com.capstone.be.user.application;

import com.capstone.be.global.api.error.GeneralErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.dto.res.UserProfileResponse;
import com.capstone.be.user.entity.User;
import com.capstone.be.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserProfileResponse getUserProfile(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.BAD_REQUEST));

        return User.of(user);
    }
}
