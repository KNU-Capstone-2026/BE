package com.capstone.be.project.presentation;


import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.application.ProjectCommandService;
import com.capstone.be.project.application.ProjectQueryService;
import com.capstone.be.project.presentation.dto.req.ProjectRequest;
import com.capstone.be.project.presentation.dto.res.*;
import com.capstone.be.project.enums.MemberCount;
import com.capstone.be.project.enums.ProjectStatus;
import com.capstone.be.user.domain.enums.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ProjectController {


    private final ProjectCommandService projectCommandService;
    private final ProjectQueryService projectQueryService;


    @GetMapping
    public ResponseEntity<CommonResponse<PageResponse<ProjectResponse>>> getAllProjects(
            Pageable pageable
    ) {
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        projectQueryService.getAllProjects(pageable)
                )
        );
    }


    @GetMapping("/{projectId}")
    public ResponseEntity<CommonResponse<ProjectDetailResponse>> getProjectDetail(
            @PathVariable("projectId") Long projectId
    ) {
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        projectQueryService.getProjectDetail(
                                projectId
                        )
                )
        );
    }


    @PostMapping
    public ResponseEntity<CommonResponse<ProjectDetailResponse>> createProject(
            @RequestBody ProjectRequest request,
            @AuthenticationPrincipal Long userId
    ){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        CommonResponse.onSuccess(
                                projectCommandService.createProject(
                                        request, userId
                                )
                        )
                );
    }



    @PatchMapping("/{projectId}")
    public ResponseEntity<CommonResponse<ProjectDetailResponse>> updateProject(
            @PathVariable Long projectId,
            @RequestBody ProjectRequest request,
            @AuthenticationPrincipal Long userId
    ){

        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        projectCommandService.updateProject(
                                projectId, request, userId
                        )
                )
        );
    }


    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long projectId,
            @AuthenticationPrincipal Long userId
    ){

        projectCommandService.deleteProject(projectId, userId);

        return ResponseEntity.noContent().build();
    }

}
