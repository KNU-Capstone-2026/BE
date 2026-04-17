package com.capstone.be.user.application;

import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.domain.repository.UserRepository;
import com.capstone.be.user.presentation.dto.req.UserProfileRequest;
import com.capstone.be.user.presentation.dto.res.UserProfileResponse;
import com.capstone.be.user.domain.entity.User;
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

        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.BAD_REQUEST));

        return UserProfileResponse.from(user);
    }


    @Transactional
    public UserProfileResponse updateMyProfile(
            UserProfileRequest request,
            Long userId
            ) {

        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.BAD_REQUEST));

        user.updateProfile(request);

        return UserProfileResponse.from(user);
    }

}
