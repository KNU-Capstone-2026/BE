package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.error.domain.ProjectErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.entity.Project;
import com.capstone.be.project.enums.MemberCount;
import com.capstone.be.project.infrastructure.ProjectRepository;
import com.capstone.be.project.infrastructure.ProjectUserRepository;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.project.presentation.dto.res.ProjectResponse;
import com.capstone.be.user.enums.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProjectQueryServiceImpl implements ProjectQueryService {

    private final ProjectRepository projectRepository;
    private final ProjectUserRepository projectUserRepository;

    @Override
    public PageResponse<ProjectResponse> getAllProjects(Pageable pageable) {

        Page<Project> projects = projectRepository.findAll(pageable);

        return PageResponse.of(
                projects,
                project -> ProjectResponse.from(project, getPartMembers(project))
        );

    }

    @Override
    public ProjectDetailResponse getProjectDetail(Long projectId) {

        Project project = getProject(projectId);

        Map<Part, MemberCount> members = getPartMembers(project);

        return ProjectDetailResponse.from(project, members);
    }


    // =============================
    // ====      Getter          ===
    // =============================

    private Project getProject(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(()-> new BusinessException(ProjectErrorCode.NOT_FOUND_PROJECT));
    }

    private Map<Part, MemberCount> getPartMembers(Project project) {

        Long projectId = project.getId();

        Map<Part, MemberCount> members = new HashMap<>();

        for (Part part : Part.values()) {
            long currentCount = projectUserRepository.countByProjectIdAndPart(projectId, part);

            members.put(part, new MemberCount(
                    getMaxMemberByPart(project, part),
                    currentCount
            ));
        }

        return members;

    }

    private int getMaxMemberByPart(Project project, Part part) {
        return switch (part) {
            case PM -> project.getMaxPmMembers();
            case DESIGN -> project.getMaxDeMembers();
            case FRONTEND -> project.getMaxFeMembers();
            case BACKEND -> project.getMaxBeMembers();
        };
    }

}
