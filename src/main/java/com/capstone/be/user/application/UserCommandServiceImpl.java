package com.capstone.be.user.application;

import com.capstone.be.user.application.dto.command.UserProfileCommand;
import com.capstone.be.user.application.dto.result.UserProfileResult;
import com.capstone.be.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandServiceImpl implements UserCommandService {

    private final UserQueryService userQueryService;

    public UserProfileResult updateMyProfile(
            UserProfileCommand command
    ) {

        User user = userQueryService.getUser(command.userId());

        user.updateProfile(command);

        return UserProfileResult.from(user);
    }

}
