package com.capstone.be.user.application;

import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.application.dto.command.UserProfileCommand;
import com.capstone.be.user.application.dto.result.UserProfileResult;
import com.capstone.be.user.domain.repository.UserRepository;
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
    public UserProfileResult getUserProfile(Long userId) {

        User user = getUser(userId);

        return UserProfileResult.from(user);
    }


    @Transactional
    public UserProfileResult updateMyProfile(
            UserProfileCommand command,
            Long userId
            ) {

        User user = getUser(userId);

        user.updateProfile(command);

        return UserProfileResult.from(user);
     }


    //  =======================
    //  ===     PRIVATE     ===
    //  =======================

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(
                        () -> new BusinessException(UserErrorCode.NOT_FOUND_USER)
                );
    }

}
