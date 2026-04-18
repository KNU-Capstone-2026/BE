package com.capstone.be.project.application;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.project.presentation.dto.res.ProjectResponse;
import org.springframework.data.domain.Pageable;

public interface ProjectQueryService {
    PageResponse<ProjectResponse> getAllProjects(Pageable pageable);

    ProjectDetailResponse getProjectDetail(Long projectId);

    Project getProject(Long projectId);
}
