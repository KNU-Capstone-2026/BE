package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.entity.Project;
import com.capstone.be.project.enums.MemberCount;
import com.capstone.be.project.enums.ProjectStatus;
import com.capstone.be.user.domain.enums.Part;

import java.util.HashMap;
import java.util.Map;

public record ProjectDetailResponse (

        long projectId,

        String projectName,

        String description,

        Map<Part, MemberCount> members,

        ProjectStatus status

)
{
    public static ProjectDetailResponse from(Project project, Map<Part, MemberCount> members) {

        return new ProjectDetailResponse(
                project.getId(),
                project.getProjectName(),
                project.getDescription(),
                members,
                project.getStatus()
        );
    }
}
