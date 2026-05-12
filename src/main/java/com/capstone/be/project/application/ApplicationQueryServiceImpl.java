package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.ApplicationErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.application.dto.command.GetAllApplicationCommand;
import com.capstone.be.project.application.dto.command.GetApplicationCommand;
import com.capstone.be.project.application.dto.result.ApplicationDetailResult;
import com.capstone.be.project.application.dto.result.ApplicationResult;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.infrastructure.ApplicationRepository;
import com.capstone.be.project.presentation.dto.res.ApplicationDetailResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationQueryServiceImpl implements ApplicationQueryService {


    private final ApplicationRepository applicationRepository;
    private final ProjectQueryService projectQueryService;

    @Override
    public PageResponse<ApplicationResult> getAllProjectApplications(GetAllApplicationCommand command) {

        validateProjectCreator(projectQueryService.getProject(command.projectId()), command.userId());

        Page<Application> applications = applicationRepository.findAll(command.pageable());

        return PageResponse.of(applications, ApplicationResult::from);
    }


    @Override
    public ApplicationDetailResult getProjectApplication(GetApplicationCommand command) {

        Application application = getApplication(command.applicationId());

        validateApplicationUser(application, projectQueryService.getProject(command.projectId()), command.userId());

        return ApplicationDetailResult.from(application, command.userId());
    }

    public Application getApplication(Long applicationId) {
        return applicationRepository.findById(applicationId)
                .orElseThrow(
                        () -> new BusinessException(ApplicationErrorCode.NOT_FOUND_APPLICATION)
                );
    }


    //  =======================
    //  ===     PRIVATE     ===
    //  =======================


    //  =======================
    //  ====     VALID     ====
    //  =======================

    // 신청서 작성 유저 or 해당 프로젝트 리더 여부
    private void validateApplicationUser(Application application, Project project, Long userId) {
        if(!application.getUser().getId().equals(userId) ||
                !project.getCreator().getId().equals(userId)
        ) {
            throw new BusinessException(ApplicationErrorCode.FORBIDDEN_APPLICATION_USER);
        }
    }

    // 해당 프로젝트 리더 여부
    private void validateProjectCreator(Project project, Long userId) {
        if(!project.getCreator().getId().equals(userId)) {
            throw new BusinessException(ApplicationErrorCode.FORBIDDEN_APPLICATION_USER);
        }
    }
}
