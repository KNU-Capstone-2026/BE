package com.capstone.be.project.application;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.project.presentation.dto.res.ProjectResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectQueryServiceImpl implements ProjectQueryService {

    @Override
    public PageResponse<ProjectResponse> getAllProjects() {
        return null;
    }

    @Override
    public ProjectDetailResponse getProjectDetail(Long projectId) {
        return null;
    }
}
