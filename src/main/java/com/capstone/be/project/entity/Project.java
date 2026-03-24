package com.capstone.be.project.entity;

import com.capstone.be.project.enums.ProjectStatus;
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
    private int beMembers;

    @Column(nullable = false)
    private int feMembers;

    @Column(nullable = false)
    private int deMembers;

    @Column(nullable = false)
    private int pmMembers;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;

}
