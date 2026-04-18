package com.capstone.be.project.application;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.presentation.dto.res.ApplicationDetailResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import org.springframework.data.domain.Pageable;

public interface ApplicationQueryService {
    PageResponse<ApplicationResponse> getAllProjectApplications(Long projectId, Long userId, Pageable pageable);

    ApplicationDetailResponse getProjectApplication(Long projectId, Long applicationId, Long userId);

    Application getApplication(Long applicationId);
}
