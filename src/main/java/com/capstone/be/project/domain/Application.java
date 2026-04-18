package com.capstone.be.project.domain;

import com.capstone.be.global.entity.BaseEntity;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.project.presentation.dto.req.ApplicationRequest;
import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.domain.enums.Part;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "applications",
        uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "project_id"})
    }
)
@Builder
public class Application extends BaseEntity {

    @Column(nullable = false)
    private String motivation;

    @Column(nullable = false)
    private Part part;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectApplicationStatus status = ProjectApplicationStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    public static Application from(ApplicationRequest request, User user, Project project) {

        return Application.builder()
                .motivation(request.motivation())
                .part(request.part())
                .project(project)
                .user(user)
                .build();

    }

    public void updateApplication(ApplicationRequest request) {
        this.motivation = request.motivation();
        this.part = request.part();
    }

    public void updateApplicationStatus(ApplicationStatusRequest request) {
        this.status = request.status();
    }

    public boolean isAccept() {
        return this.status == ProjectApplicationStatus.APPROVED;
    }

}
