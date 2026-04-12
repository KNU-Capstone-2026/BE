package com.capstone.be.project.domain;

import com.capstone.be.project.domain.enums.ProjectStatus;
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

}
