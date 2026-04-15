package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.ApplicationErrorCode;
import com.capstone.be.global.api.error.domain.ProjectErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.infrastructure.ApplicationRepository;
import com.capstone.be.project.infrastructure.ProjectRepository;
import com.capstone.be.project.presentation.dto.res.ApplicationDetailResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationQueryServiceImpl implements ApplicationQueryService {


    private final ApplicationRepository applicationRepository;
    private final ProjectRepository projectRepository;

    @Override
    public PageResponse<ApplicationResponse> getAllProjectApplications(Long projectId, Long userId) {
        return null;
    }


    @Override
    public ApplicationDetailResponse getProjectApplication(Long projectId, Long applicationId, Long userId) {

        Application application = getApplication(applicationId);

        validateApplicationUser(application, getProject(projectId), userId);

        return ApplicationDetailResponse.of(application, userId);
    }

    //  =======================
    //  ===     PRIVATE     ===
    //  =======================

    private Application getApplication(Long applicationId) {
        return applicationRepository.findById(applicationId)
                .orElseThrow(
                        () -> new BusinessException(ApplicationErrorCode.NOT_FOUND_APPLICATION)
                );
    }

    private Project getProject(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(
                        () -> new BusinessException(ProjectErrorCode.NOT_FOUND_PROJECT)
                );
    }



    //  =======================
    //  ====     VALID     ====
    //  =======================

    // 신청서 작성 유저 or 해당 프로젝트 장 확인 여부
    private void validateApplicationUser(Application application, Project project, Long userId) {
        if(!application.getUser().getId().equals(userId) ||
                !project.getCreator().getId().equals(userId)
        ) {
            throw new BusinessException(ApplicationErrorCode.FORBIDDEN_APPLICATION_USER);
        }
    }
}
