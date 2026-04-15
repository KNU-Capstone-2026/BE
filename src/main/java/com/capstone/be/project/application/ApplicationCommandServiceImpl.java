package com.capstone.be.project.application;

import com.capstone.be.project.presentation.dto.req.ApplicationRequest;
import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationStatusResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationCommandServiceImpl implements ApplicationCommandService {

    @Override
    public ApplicationResponse createProjectApplication(Long projectId, ApplicationRequest request, Long userId) {

        return null;
    }

    @Override
    public void deleteProjectApplication(Long projectId, Long applicationId, Long userId) {

    }

    @Override
    public ApplicationStatusResponse updateProjectApplication(Long projectId, Long applicationId, ApplicationStatusRequest request, Long userId) {
        return null;
    }
}
