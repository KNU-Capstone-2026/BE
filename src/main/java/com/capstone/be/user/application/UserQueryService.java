package com.capstone.be.user.application;


import com.capstone.be.user.application.dto.result.UserProfileResult;
import com.capstone.be.user.domain.User;

public interface UserQueryService {

    UserProfileResult getUserProfile(Long userId);
    User getUser(Long userId);

}
