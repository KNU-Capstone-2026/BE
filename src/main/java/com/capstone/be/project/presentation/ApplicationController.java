package com.capstone.be.project.presentation;

import com.capstone.be.global.api.response.CommonResponse;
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
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ApplicationController {


    @GetMapping("/{projectId}/applications")
    public ResponseEntity<CommonResponse<List<ApplicationResponse>>> getProjectApplications(
            @PathVariable Long projectId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        List.of(
                                new ApplicationResponse(
                                        0L, "짭상혁",
                                        Part.BACKEND,
                                        LocalDateTime.now().withNano(0),
                                        ProjectApplicationStatus.PENDING
                                )
                        )
                )
        );
    }


    @GetMapping("/{projectId}/applications/{applicationId}")
    public ResponseEntity<CommonResponse<ApplicationDetailResponse>> getProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId
    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        new ApplicationDetailResponse(
                                applicationId, "짭상혁",
                                "주제가 흥미로워 지원하게 되었습니다.",
                                Part.BACKEND,
                                LocalDateTime.now().withNano(0),
                                ProjectApplicationStatus.PENDING
                        )
                )
        );
    }


    @PostMapping("/{projectId}/applications")
    public ResponseEntity<CommonResponse<ApplicationResponse>> createProjectApplication(
            @PathVariable Long projectId,
            @RequestBody ApplicationRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(
                        CommonResponse.onSuccess(
                                new ApplicationResponse(
                                        0L,
                                        "ZERO",
                                        request.part(),
                                        LocalDateTime.now().withNano(0),
                                        ProjectApplicationStatus.PENDING
                                )
                        )
                );
    }


    @DeleteMapping("/{projectId}/applications/{applicationId}")
    public ResponseEntity<Void> deleteProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId
    ){
        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/{projectId}/applications/{applicationId}/status")
    public ResponseEntity<CommonResponse<ApplicationStatusResponse>> updateProjectApplication(
            @PathVariable Long projectId,
            @PathVariable Long applicationId,
            @RequestBody ApplicationStatusRequest request

    ){
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        new ApplicationStatusResponse(
                                0L,
                                Part.BACKEND,
                                request.status(),
                                LocalDateTime.now().withNano(0)
                        )
                )
        );
    }
}
