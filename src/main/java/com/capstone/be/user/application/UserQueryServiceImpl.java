package com.capstone.be.user.application;

import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.application.dto.command.UserProfileCommand;
import com.capstone.be.user.application.dto.result.UserProfileResult;
import com.capstone.be.user.domain.UserRepository;
import com.capstone.be.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserQueryServiceImpl implements UserQueryService {

    private final UserRepository userRepository;

//    private final ApplicationEventPublisher eventPublisher;

//    @TransactionalEventListener
    public UserProfileResult getUserProfile(Long userId) {

        User user = getUser(userId);

        return UserProfileResult.from(user);
    }


    //  =======================
    //  ===     PRIVATE     ===
    //  =======================

    public User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(
                        () -> new BusinessException(UserErrorCode.NOT_FOUND_USER)
                );
    }

}
