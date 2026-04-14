package com.capstone.be.project.application;


import com.capstone.be.project.presentation.dto.req.ProjectRequest;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;

public interface ProjectCommandService {


    ProjectDetailResponse createProject(ProjectRequest request, Long userId);

    ProjectDetailResponse updateProject(Long projectId, ProjectRequest request, Long userId);

    void deleteProject(Long projectId, Long userId);
}
