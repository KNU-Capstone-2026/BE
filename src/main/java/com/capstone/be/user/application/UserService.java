package com.capstone.be.user.application;

import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.presentation.dto.req.UserProfileRequest;
import com.capstone.be.user.presentation.dto.res.UserProfileResponse;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.infrastructure.UserRepository;
import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

//    private final ApplicationEventPublisher eventPublisher;

//    @TransactionalEventListener
    @Transactional(readOnly = true)
    public UserProfileResponse getUserProfile(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.BAD_REQUEST));

        return User.of(user);
    }


    @Transactional
    public UserProfileResponse updateMyProfile(
            UserProfileRequest request,
            Long userId
            ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.BAD_REQUEST));

        user.updateProfile(request);

        return User.of(user);
    }

}
