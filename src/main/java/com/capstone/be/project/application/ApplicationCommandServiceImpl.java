package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.ApplicationErrorCode;
import com.capstone.be.global.api.error.domain.ProjectErrorCode;
import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.domain.ProjectUser;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.project.domain.enums.ProjectRole;
import com.capstone.be.project.infrastructure.ApplicationRepository;
import com.capstone.be.project.infrastructure.ProjectRepository;
import com.capstone.be.project.infrastructure.ProjectUserRepository;
import com.capstone.be.project.presentation.dto.req.ApplicationRequest;
import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationStatusResponse;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApplicationCommandServiceImpl implements ApplicationCommandService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final ProjectUserRepository projectUserRepository;

    @Override
    @Transactional
    public ApplicationResponse createProjectApplication(
            Long projectId, ApplicationRequest request, Long userId
    ) {

        User user = getUser(userId);
        Project project = getProject(projectId);

        validateExistsProjectUser(userId, projectId);
        validateExistsApplication(userId, projectId);

        Application application = Application.from(request, user, project);

        applicationRepository.save(application);

        return ApplicationResponse.from(application);

    }


    @Override
    @Transactional
    public void deleteProjectApplication(Long projectId, Long applicationId, Long userId) {

        Application application = getApplication(applicationId);

        validateProjectApplication(projectId, application);
        validateApplicationCreator(userId, application);


        applicationRepository.deleteById(applicationId);

    }


    @Override
    @Transactional
    public ApplicationResponse updateProjectApplication(
            Long projectId, Long applicationId, ApplicationRequest request, Long userId
    ) {

        Application application = getApplication(applicationId);

        validateProjectApplication(projectId, application);
        validateApplicationCreator(userId, application);

        application.updateApplication(request);

        return ApplicationResponse.from(application);

    }

    @Override
    @Transactional
    public ApplicationStatusResponse updateProjectApplicationStatus(
            Long projectId, Long applicationId, ApplicationStatusRequest request, Long userId
    ) {

        validateProjectLeader(userId, projectId);

        Application application = getApplication(applicationId);

        validateProjectApplication(projectId, application);

        validateExistsApplicationStatus(application);

        application.updateApplicationStatus(request);

        if(application.isAccept()) {
            ProjectUser projectUser = ProjectUser.from(application);
            projectUserRepository.save(projectUser);
        }

        return ApplicationStatusResponse.from(application);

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

    // 해당 프로젝트 참여자 여부
    private void validateExistsProjectUser(Long userId, Long projectId) {
        if(projectUserRepository.existsByProjectIdAndUserId(projectId, userId)) {
            throw new BusinessException(ProjectErrorCode.ALREADY_EXISTS_PROJECT_USER);
        }
    }

    // 해당 프로젝트 신청서 존재 여부
    private void validateExistsApplication(Long userId, Long projectId) {
        if(applicationRepository.existsByProjectIdAndUserId(projectId, userId)) {
            throw new BusinessException(ApplicationErrorCode.ALREADY_EXIST_APPLICATION);
        }
    }

    // 해당 프로젝트의 신청서 존재 여부
    private void validateProjectApplication(Long projectId, Application application) {
        if(!application.getProject().getId().equals(projectId)) {
            throw new BusinessException(ApplicationErrorCode.NOT_FOUND_APPLICATION);
        }
    }

    // 해당 프로젝트 신청 작성자 확인
    private  void validateApplicationCreator(Long userId, Application application){
        if(!application.getUser().getId().equals(userId)) {
            throw new BusinessException(ApplicationErrorCode.FORBIDDEN_APPLICATION_USER);
        }
    }

    // 해당 프로젝트 신청 승인 권한 여부
    private void validateProjectLeader(Long userId, Long projectId) {
        if(!projectUserRepository.existsByProjectIdAndUserIdAndRole(projectId, userId, ProjectRole.LEADER)){
            throw new BusinessException(ApplicationErrorCode.FORBIDDEN_APPLICATION_USER);
        }
    }

    // 해당 신청서 처리 마감 여부
    private void validateExistsApplicationStatus(Application application) {
        if(!application.getStatus().equals(ProjectApplicationStatus.PENDING)){
            throw new BusinessException(ApplicationErrorCode.ALREADY_PROCESS_APPLICATION);
        }
    }

}
