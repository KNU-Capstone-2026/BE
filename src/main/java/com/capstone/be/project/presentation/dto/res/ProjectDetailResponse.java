package com.capstone.be.project.presentation.dto.res;

import com.capstone.be.project.enums.MemberCount;
import com.capstone.be.project.enums.ProjectStatus;
import com.capstone.be.user.domain.enums.Part;

import java.util.Map;

public record ProjectDetailResponse (

        long projectId,

        String projectName,

        String description,

        Map<Part, MemberCount> members,

        ProjectStatus status

)
{ }
