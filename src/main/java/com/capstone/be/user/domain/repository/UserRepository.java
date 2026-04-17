package com.capstone.be.user.domain.repository;

import com.capstone.be.user.domain.entity.User;

public interface UserRepository {
    void save(User user);
    User findByUserId(String userId);

}
