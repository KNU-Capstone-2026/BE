package com.capstone.be.project.presentation;

import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.application.ApplicationCommandService;
import com.capstone.be.project.application.ApplicationQueryService;
import com.capstone.be.project.presentation.dto.req.ApplicationRequest;
import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;
import com.capstone.be.project.presentation.dto.res.ApplicationDetailResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationStatusResponse;
import com.capstone.be.project.enums.ProjectApplicationStatus;
import com.capstone.be.user.domain.enums.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ApplicationController {

    private final ApplicationCommandService applicationCommandService;
    private final ApplicationQueryService applicationQueryService;

    @GetMapping("/{projectId}/applications")
    public ResponseEntity<CommonResponse<PageResponse<ApplicationResponse>>> getAllProjectApplications(
            @PathVariable Long projectId,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        applicationQueryService.getAllProjectApplications(
                                projectId, userId
                        )
                )
        );
    }


    @GetMapping("/{projectId}/applications/{applicationId}")
    public ResponseEntity<CommonResponse<ApplicationDetailResponse>> getProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        applicationQueryService.getProjectApplication(
                                projectId, applicationId, userId
                        )
                )
        );
    }


    @PostMapping("/{projectId}/applications")
    public ResponseEntity<CommonResponse<ApplicationResponse>> createProjectApplicationDetail(
            @PathVariable Long projectId,
            @RequestBody ApplicationRequest request,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(
                        CommonResponse.onSuccess(
                                applicationCommandService.createProjectApplication(
                                        projectId, request, userId
                                )
                        )
                );
    }


    @DeleteMapping("/{projectId}/applications/{applicationId}")
    public ResponseEntity<Void> deleteProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @AuthenticationPrincipal Long userId
    ){

        applicationCommandService.deleteProjectApplication(
                projectId, applicationId, userId
        );

        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/{projectId}/applications/{applicationId}/status")
    public ResponseEntity<CommonResponse<ApplicationStatusResponse>> updateProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @RequestBody ApplicationStatusRequest request,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        applicationCommandService.updateProjectApplication(
                                projectId, applicationId, request,userId
                        )
                )
        );
    }
}
