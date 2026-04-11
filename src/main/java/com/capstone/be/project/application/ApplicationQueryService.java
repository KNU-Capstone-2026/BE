package com.capstone.be.project.application;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationDetailResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;

public interface ApplicationQueryService {
    PageResponse<ApplicationResponse> getAllProjectApplications(Long projectId, Long userId);

    ApplicationDetailResponse getProjectApplication(Long projectId, Long applicationId, Long userId);
}
