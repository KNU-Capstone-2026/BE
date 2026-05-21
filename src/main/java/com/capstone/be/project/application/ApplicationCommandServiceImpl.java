package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.ApplicationErrorCode;
import com.capstone.be.global.api.error.domain.ProjectErrorCode;
import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.project.application.dto.command.ApplicationStatusCommand;
import com.capstone.be.project.application.dto.command.CreateApplicationCommand;
import com.capstone.be.project.application.dto.command.DeleteApplicationCommand;
import com.capstone.be.project.application.dto.command.UpdateApplicationCommand;
import com.capstone.be.project.application.dto.result.ApplicationResult;
import com.capstone.be.project.application.dto.result.ApplicationStatusResult;
import com.capstone.be.project.domain.Application;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.domain.ProjectUser;
import com.capstone.be.project.domain.enums.ProjectApplicationStatus;
import com.capstone.be.project.domain.enums.ProjectRole;
import com.capstone.be.project.infrastructure.ApplicationRepository;
import com.capstone.be.project.infrastructure.ProjectUserRepository;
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
    private final ProjectUserRepository projectUserRepository;

    private final ProjectQueryService projectQueryService;
    private final ApplicationQueryService applicationQueryService;

    @Override
    @Transactional
    public ApplicationResult createProjectApplication(
            CreateApplicationCommand command
    ) {

        User user = getUser(command.userId());
        Project project = projectQueryService.getProject(command.projectId());

        validateExistsProjectUser(command.userId(), command.projectId());
        validateExistsApplication(command.userId(), command.projectId());

        Application application = Application.from(
                command.request().motivation(), command.request().part(), user, project
        );

        applicationRepository.save(application);

        return ApplicationResult.from(application);
    }


    @Override
    @Transactional
    public void deleteProjectApplication(DeleteApplicationCommand command) {

        Application application = applicationQueryService.getApplication(command.applicationId());

        validateProjectApplication(command.projectId(), application);
        validateApplicationCreator(command.userId(), application);

        applicationRepository.deleteById(command.applicationId());

    }


    @Override
    @Transactional
    public ApplicationResult updateProjectApplication(
            UpdateApplicationCommand command
    ) {

        Application application = applicationQueryService.getApplication(command.applicationId());

        validateProjectApplication(command.projectId(), application);
        validateApplicationCreator(command.userId(), application);

        application.updateApplication(command.request().motivation(), command.request().part());

        return ApplicationResult.from(application);

    }

    @Override
    @Transactional
    public ApplicationStatusResult updateProjectApplicationStatus(
            ApplicationStatusCommand command
    ) {

        validateProjectLeader(command.userId(), command.projectId());

        Application application = applicationQueryService.getApplication(command.applicationId());

        validateProjectApplication(command.projectId(), application);

        validateExistsApplicationStatus(application);

        application.updateApplicationStatus(command.request().status());

        if(application.isAccept()) {
            ProjectUser projectUser = ProjectUser.from(application);
            projectUserRepository.save(projectUser);
        }

        return ApplicationStatusResult.from(application);

    }


    //  =======================
    //  ===     PRIVATE     ===
    //  =======================

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(
                        () -> new BusinessException(UserErrorCode.NOT_FOUND_USER)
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
