package com.capstone.be.project.presentation;

import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.application.ApplicationCommandService;
import com.capstone.be.project.application.ApplicationQueryService;
import com.capstone.be.project.application.dto.command.*;
import com.capstone.be.project.presentation.dto.req.ApplicationRequest;
import com.capstone.be.project.presentation.dto.req.ApplicationStatusRequest;
import com.capstone.be.project.presentation.dto.res.ApplicationDetailResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationResponse;
import com.capstone.be.project.presentation.dto.res.ApplicationStatusResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ApplicationController {

    private final ApplicationCommandService applicationCommandService;
    private final ApplicationQueryService applicationQueryService;

    @GetMapping("/{projectId}/applications")
    public ResponseEntity<CommonResponse<PageResponse<ApplicationResponse>>> getAllProjectApplications(
            @PathVariable Long projectId,
            @AuthenticationPrincipal Long userId,
            Pageable pageable
    ){

        PageResponse<ApplicationResponse> response =
                applicationQueryService
                        .getAllProjectApplications(
                                GetAllApplicationCommand.of(projectId, userId, pageable)
                        )
                        .map(ApplicationResponse::from);

        return ResponseEntity.ok(CommonResponse.onSuccess(response));
    }


    @GetMapping("/{projectId}/applications/{applicationId}")
    public ResponseEntity<CommonResponse<ApplicationDetailResponse>> getProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        ApplicationDetailResponse.from(
                            applicationQueryService.getProjectApplication(
                                    GetApplicationCommand.of(projectId, applicationId, userId)
                            )
                        )
                )
        );
    }


    @PostMapping("/{projectId}/applications")
    public ResponseEntity<CommonResponse<ApplicationResponse>> createProjectApplication(
            @PathVariable Long projectId,
            @RequestBody ApplicationRequest request,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(
                       CommonResponse.onSuccess(
                               ApplicationResponse.from(
                                    applicationCommandService.createProjectApplication(
                                            CreateApplicationCommand.of(
                                                    projectId, request, userId
                                            )
                                    )
                               )
                        )
                );
    }


    @DeleteMapping("/{projectId}/applications/{applicationId}")
    public ResponseEntity<CommonResponse<Void>> deleteProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @AuthenticationPrincipal Long userId
    ){

        applicationCommandService.deleteProjectApplication(
                DeleteApplicationCommand.of(projectId, applicationId, userId)
        );

        return ResponseEntity.ok(
                CommonResponse.onSuccess(null)
        );
    }


    @PatchMapping("/{projectId}/applications/{applicationId}")
    public ResponseEntity<CommonResponse<ApplicationResponse>> updateProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @RequestBody ApplicationRequest request,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        ApplicationResponse.from(
                            applicationCommandService.updateProjectApplication(
                                    UpdateApplicationCommand.of(
                                            projectId, applicationId, request, userId
                                    )
                            )
                        )
                )
        );
    }

    @PatchMapping("/{projectId}/applications/{applicationId}/status")
    public ResponseEntity<CommonResponse<ApplicationStatusResponse>> updateProjectApplicationStatus(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @RequestBody ApplicationStatusRequest request,
            @AuthenticationPrincipal Long userId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        ApplicationStatusResponse.from(
                            applicationCommandService.updateProjectApplicationStatus(
                                    ApplicationStatusCommand.of(
                                            projectId, applicationId, request, userId
                                    )
                            )
                        )
                )
        );
    }
}
