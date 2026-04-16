package com.capstone.be.user.domain;

import com.capstone.be.user.domain.enums.Part;
import com.capstone.be.user.domain.enums.UserRole;
import com.capstone.be.user.presentation.dto.req.UserProfileRequest;
import com.capstone.be.user.presentation.dto.res.UserProfileResponse;
import com.capstone.be.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
@Builder
public class User extends BaseEntity {

    private String nickName;

    private String description;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    private Part part;

    @Column(nullable = false)
    private String provider;

    @Column(nullable = false)
    private String providerId;

    @Builder.Default
    @Column(nullable = false)
    private int followers = 0;

    @Builder.Default
    @Column(nullable = false)
    private int following = 0;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role = UserRole.ROLE_USER;

    public static UserProfileResponse of(User user) {
        return new UserProfileResponse(
                user.getId(),
                user.getNickName(),
                user.getDescription(),
                user.email,
                user.getPart()
        );
    }

    public void updateProfile(UserProfileRequest profileRequest) {
        this.nickName = profileRequest.nickName();
        this.description = profileRequest.description();
        this.email = profileRequest.email();
        this.part = profileRequest.part();
    }

    public void increaseFollowersCount() {
        followers++;
    }

    public void decreaseFollowersCount() {
        followers = Math.max(0, followers - 1);
    }

    public void increaseFollowingCount() {
        following++;
    }

    public void decreaseFollowingCount() {
        following = Math.max(0, following - 1);
    }
}
