package com.capstone.be.project.application;


import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.domain.enums.MemberCount;
import com.capstone.be.project.infrastructure.ProjectRepository;
import com.capstone.be.project.presentation.dto.req.ProjectRequest;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.project.presentation.dto.res.ProjectResponse;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.domain.enums.Part;
import com.capstone.be.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class ProjectCommandServiceImpl implements ProjectCommandService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;


    @Override
    public ProjectDetailResponse createProject(ProjectRequest request, Long userId) {

        User user = getUser(userId);

        Project project = Project.createProject(request, user);

        projectRepository.save(project);

        return ProjectDetailResponse.from(project, createProjectMembers(project));
    }

    @Override
    public ProjectDetailResponse updateProject(Long projectId, ProjectRequest request, Long userId) {
        return null;
    }

    @Override
    public void deleteProject(Long projectId, Long userId) {

    }


    //  =======================
    //  ====    PRIVATE     ===
    //  =======================


    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(UserErrorCode.NOT_FOUND_USER));
    }

    private Map<Part, MemberCount> createProjectMembers(Project project) {

        Map<Part, MemberCount> members = new HashMap<>();

        for(Part part : Part.values()) {
            members.put(part, new MemberCount(project.getMaxMemberByPart(part), 0));
        }

        return members;
    }
}
