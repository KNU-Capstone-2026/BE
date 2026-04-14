package com.capstone.be.project.application;

import com.capstone.be.project.presentation.dto.req.ApplicationRequest;
import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationStatusResponse;

public interface ApplicationCommandService {
    ApplicationResponse createProjectApplication(Long projectId, ApplicationRequest request, Long userId);

    void deleteProjectApplication(Long projectId, Long applicationId, Long userId);

    ApplicationStatusResponse updateProjectApplication(Long projectId, Long applicationId, ApplicationStatusRequest request, Long userId);
}
