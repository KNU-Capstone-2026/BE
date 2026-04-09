package com.capstone.be.user.application;

import com.capstone.be.global.api.error.GeneralErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.dto.req.UserProfileRequest;
import com.capstone.be.user.dto.res.UserProfileResponse;
import com.capstone.be.user.entity.User;
import com.capstone.be.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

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
