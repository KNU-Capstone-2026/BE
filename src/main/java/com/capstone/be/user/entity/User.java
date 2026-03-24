package com.capstone.be.user.entity;

import com.capstone.be.user.enums.Part;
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

    @Column(nullable = false)
    private String nickName;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Part part;

    @Column(nullable = false)
    private String providerId;

    @Builder.Default
    @Column(nullable = false)
    private int followers = 0;

    @Builder.Default
    @Column(nullable = false)
    private int following = 0;

}
