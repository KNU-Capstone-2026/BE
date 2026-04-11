package com.capstone.be.project.application;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.project.presentation.dto.res.ProjectResponse;

public interface ProjectQueryService {
    PageResponse<ProjectResponse> getAllProjects();

    ProjectDetailResponse getProjectDetail(Long projectId);
}
