package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.ApplicationErrorCode;
import com.capstone.be.global.api.error.domain.ProjectErrorCode;
import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.infrastructure.ApplicationRepository;
import com.capstone.be.project.infrastructure.ProjectRepository;
import com.capstone.be.project.infrastructure.ProjectUserRepository;
import com.capstone.be.project.presentation.dto.req.ApplicationRequest;
import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationStatusResponse;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationCommandServiceImpl implements ApplicationCommandService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final ProjectUserRepository projectUserRepository;

    @Override
    public ApplicationResponse createProjectApplication(
            Long projectId, ApplicationRequest request, Long userId
    ) {

        validateAlreadyApplication(projectId, userId);

        User user = getUser(userId);
        Project project = getProject(projectId);

        Application application = Application.from(request, user, project);

        applicationRepository.save(application);

        return ApplicationResponse.from(application);

    }


    @Override
    public void deleteProjectApplication(Long applicationId, Long userId) {

        validateApplication(applicationId);

        applicationRepository.deleteById(applicationId);

    }


    @Override
    public ApplicationResponse updateProjectApplication(
            Long projectId, Long applicationId, ApplicationRequest request, Long userId
    ) {

        Application application = getApplication(applicationId);

        application.updateApplication(request);

        return ApplicationResponse.from(application);

    }





    //  =======================
    //  ===     PRIVATE     ===
    //  =======================

    private Project getProject(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(
                        () -> new BusinessException(ProjectErrorCode.NOT_FOUND_PROJECT)
                );
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(
                        () -> new BusinessException(UserErrorCode.NOT_FOUND_USER)
                );
    }

    private Application getApplication(Long applicationId) {
        return applicationRepository.findById(applicationId)
                .orElseThrow(
                        () -> new BusinessException(ApplicationErrorCode.NOT_FOUND_APPLICATION)
                );
    }


    //  =======================
    //  ====     VALID     ====
    //  =======================

    // 해당 프로젝트에 작성한 신청서 존재 여부
    private void validateAlreadyApplication(Long userId, Long projectId) {
        if(!projectUserRepository.existsByProjectIdAndUserId(projectId, userId)) {
            throw new BusinessException(ApplicationErrorCode.ALREADY_EXIST_APPLICATION);
        }
    }

    // 해당 신청서 존재 여부
    private void validateApplication(Long applicationId) {
        if(!applicationRepository.existsById(applicationId)) {
            throw new BusinessException(ApplicationErrorCode.NOT_FOUND_APPLICATION);
        }
    }
}
