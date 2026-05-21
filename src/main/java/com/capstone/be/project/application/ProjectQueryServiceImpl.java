package com.capstone.be.project.application;

import com.capstone.be.global.api.error.domain.ProjectErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.domain.Project;
import com.capstone.be.project.domain.enums.MemberCount;
import com.capstone.be.project.infrastructure.ProjectRepository;
import com.capstone.be.project.infrastructure.ProjectUserRepository;
import com.capstone.be.project.infrastructure.dto.PartMembers;
import com.capstone.be.project.presentation.dto.res.ProjectDetailResponse;
import com.capstone.be.project.presentation.dto.res.ProjectResponse;
import com.capstone.be.user.domain.enums.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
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

    public Project getProject(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(()-> new BusinessException(ProjectErrorCode.NOT_FOUND_PROJECT));
    }

    // =============================
    // ====      Getter          ===

    // =============================

    private Map<Part, MemberCount> getPartMembers(Project project) {

        Long projectId = project.getId();

        List<PartMembers> currentMembers = projectUserRepository.countGroupByProjectId(projectId);

        return MemberCount.toMap(project, currentMembers);

    }




}
