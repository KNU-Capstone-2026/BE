package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.entity.Project;
import com.capstone.be.project.infrastructure.ProjectRepository;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.project.presentation.dto.res.ProjectResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectQueryServiceImpl implements ProjectQueryService {

    private final ProjectRepository projectRepository;

    @Override
    public PageResponse<ProjectResponse> getAllProjects() {



        return ;
    }

    @Override
    public ProjectDetailResponse getProjectDetail(Long projectId) {
        return null;
    }


    public Project getProject(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(()-> new BusinessException(GeneralErrorCode.BAD_REQUEST));
    }
}
