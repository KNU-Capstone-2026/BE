package com.capstone.be.post.entity;

import com.capstone.be.user.entity.User;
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
@Table(name = "posts")
@Builder
public class Post extends BaseEntity {

    @Column(nullable = false)
    String title;

    @Column(nullable = false)
    String content;

    String image;

    String code;

    @Builder.Default
    @Column(nullable = false)
    int likes = 0;

    @Builder.Default
    @Column(nullable = false)
    int shares = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

}
