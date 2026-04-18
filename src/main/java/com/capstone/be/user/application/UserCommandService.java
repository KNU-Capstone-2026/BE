package com.capstone.be.user.application;

import com.capstone.be.user.application.dto.command.UserProfileCommand;
import com.capstone.be.user.application.dto.result.UserProfileResult;

public interface UserCommandService {
    UserProfileResult updateMyProfile(UserProfileCommand command);
}
