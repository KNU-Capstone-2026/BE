package com.capstone.be.project.domain;

import com.capstone.be.project.domain.enums.ProjectStatus;
import com.capstone.be.global.entity.BaseEntity;
import com.capstone.be.project.presentation.dto.req.ProjectRequest;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.domain.enums.Part;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Map;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "projects")
@Builder
public class Project extends BaseEntity {

    @Column(nullable = false)
    private String projectName;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private int maxBeMembers;

    @Column(nullable = false)
    private int maxFeMembers;

    @Column(nullable = false)
    private int maxDeMembers;

    @Column(nullable = false)
    private int maxPmMembers;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;

    public static Project createProject(ProjectRequest request, User user) {

        Map<Part, Integer> members = request.maxCount();

        return Project.builder()
                .projectName(request.projectName())
                .description(request.description())
                .maxBeMembers(members.get(Part.BACKEND))
                .maxFeMembers(members.get(Part.FRONTEND))
                .maxDeMembers(members.get(Part.DESIGN))
                .maxPmMembers(members.get(Part.PM))
                .status(ProjectStatus.IN_PROGRESS)
                .creator(user)
                .build();
    }

    public int updateProject(ProjectRequest request, User user) {
        Map<Part, Integer> members = request.maxCount();

        this.projectName = request.projectName();
        this.description = request.description();
        this.maxBeMembers = members.get(Part.BACKEND);
        this.maxFeMembers = members.get(Part.FRONTEND);
        this.maxDeMembers = members.get(Part.DESIGN);
        this.maxPmMembers = members.get(Part.PM);
        this.status = ProjectStatus.IN_PROGRESS;
        this.creator = user;
        return members.get(Part.BACKEND);
    }

    public int getMaxMemberByPart(Part part) {
        return switch (part) {
            case PM -> this.maxPmMembers;
            case DESIGN -> this.maxDeMembers;
            case FRONTEND -> this.maxFeMembers;
            case BACKEND -> this.maxBeMembers;
        };
    }
}
