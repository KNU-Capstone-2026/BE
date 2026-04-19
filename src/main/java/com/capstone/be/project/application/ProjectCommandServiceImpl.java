package com.capstone.be.project.application;


import com.capstone.be.project.presentation.dto.req.ProjectRequest;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.domain.enums.Part;
import com.capstone.be.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class ProjectCommandServiceImpl implements ProjectCommandService {


    @Override
    public ProjectDetailResponse createProject(ProjectRequest request, Long userId) {
    }

    @Override
    public ProjectDetailResponse updateProject(Long projectId, ProjectRequest request, Long userId) {
    }

    @Override
    public void deleteProject(Long projectId, Long userId) {

    }
}
