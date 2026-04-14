package com.capstone.be.project.application;


import com.capstone.be.project.presentation.dto.req.ProjectRequest;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ProjectCommandServiceImpl implements ProjectCommandService {


    @Override
    public ProjectDetailResponse createProject(ProjectRequest request, Long userId) {
        return null;
    }

    @Override
    public ProjectDetailResponse updateProject(Long projectId, ProjectRequest request, Long userId) {
        return null;
    }

    @Override
    public void deleteProject(Long projectId, Long userId) {

    }
}
