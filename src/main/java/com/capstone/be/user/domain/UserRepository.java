package com.capstone.be.user.domain;

import java.util.Optional;

public interface UserRepository {
    void save(User user);
    Optional<User> findById(Long userId);
}
