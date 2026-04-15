package com.capstone.be.project.application;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.presentation.dto.res.ApplicationDetailResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationQueryServiceImpl implements ApplicationQueryService {


    @Override
    public PageResponse<ApplicationResponse> getAllProjectApplications(Long projectId, Long userId) {
        return null;
    }


    @Override
    public ApplicationDetailResponse getProjectApplication(Long projectId, Long applicationId, Long userId) {
        return null;
    }

    //  =======================
    //  ===     PRIVATE     ===
    //  =======================

    private Application getApplication(Long applicationId) {

        return ;

    }
}
