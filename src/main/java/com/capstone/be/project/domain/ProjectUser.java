package com.capstone.be.project.domain;


import com.capstone.be.project.domain.enums.ProjectRole;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.domain.enums.Part;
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
@Table(name = "project_user",
        uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "project_id"})
    }
)
@Builder
public class ProjectUser extends BaseEntity {

    @Column(nullable = false)
    private String motivation;

    @Column(nullable = false)
    private Part part;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectApplicationStatus status = ProjectApplicationStatus.PENDING;

    @Builder.Default
    @Column(nullable = false)
    private ProjectRole role = ProjectRole.MEMBER;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

}
