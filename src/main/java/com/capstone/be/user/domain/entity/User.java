package com.capstone.be.user.domain.entity;

import com.capstone.be.user.application.dto.UserProfileCommand;
import com.capstone.be.user.domain.enums.Part;
import com.capstone.be.user.domain.enums.UserRole;
import com.capstone.be.user.presentation.dto.req.UserProfileRequest;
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


    public void updateProfile(UserProfileCommand command) {
        this.nickName = command.nickName();
        this.description = command.description();
        this.email = command.email();
        this.part = command.part();
    }
}
