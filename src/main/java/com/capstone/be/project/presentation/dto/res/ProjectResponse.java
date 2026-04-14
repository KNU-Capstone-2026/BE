package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.domain.Project;
import com.capstone.be.project.domain.enums.MemberCount;
import com.capstone.be.project.domain.enums.ProjectStatus;
import com.capstone.be.user.domain.enums.Part;


import java.util.Map;

public record ProjectResponse(

        Long projectId,

        String projectName,

        Map<Part, MemberCount> members,

        ProjectStatus status

) {
    public static ProjectResponse from(Project project, Map<Part, MemberCount> members) {

        return new ProjectResponse(
                project.getId(),
                project.getProjectName(),
                members,
                project.getStatus()
        );
    }
}
