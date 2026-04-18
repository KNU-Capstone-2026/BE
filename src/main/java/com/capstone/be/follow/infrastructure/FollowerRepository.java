package com.capstone.be.follow.infrastructure;

import com.capstone.be.follow.domain.Follower;
import com.capstone.be.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FollowerRepository extends JpaRepository<Follower, Long> {

    boolean existsByFollowerAndFollowing(User follower, User following);

    Optional<Follower> findByFollowerAndFollowing(User follower, User following);

    List<Follower> findAllByFollowerId(Long followerId);

    List<Follower> findAllByFollowingId(Long followingId);
}
