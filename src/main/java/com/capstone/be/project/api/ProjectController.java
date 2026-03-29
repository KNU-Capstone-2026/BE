package com.capstone.be.project.api;


import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.project.api.dto.req.ApplicationRequest;
import com.capstone.be.project.api.dto.req.ApplicationStatusRequest;
import com.capstone.be.project.api.dto.req.ProjectRequest;
import com.capstone.be.project.api.dto.res.*;
import com.capstone.be.project.enums.MemberCount;
import com.capstone.be.project.enums.ProjectApplicationStatus;
import com.capstone.be.project.enums.ProjectStatus;
import com.capstone.be.user.enums.Part;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projects")
public class ProjectController {


    @GetMapping
    public ResponseEntity<CommonResponse<List<ProjectResponse>>> getAllProjects() {
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                    List.of(
                        new ProjectResponse(
                                0L,"수면용사",
                                Map.of(Part.BACKEND, new MemberCount(0, 3),
                                        Part.FRONTEND, new MemberCount (0, 3),
                                        Part.DESIGN, new MemberCount(0, 3),
                                        Part.PM, new MemberCount(1, 1)
                                        ),
                                ProjectStatus.IN_PROGRESS
                        ),
                        new ProjectResponse(
                                1L,"Hello-World",
                                Map.of(Part.BACKEND, new MemberCount(0, 3),
                                        Part.FRONTEND, new MemberCount (0, 3),
                                        Part.DESIGN, new MemberCount(0, 3),
                                        Part.PM, new MemberCount(1, 1)
                                ),
                                ProjectStatus.IN_PROGRESS
                        )
                    )
                )
        );
    }


    @GetMapping("/{projectId}")
    public ResponseEntity<CommonResponse<ProjectDetailResponse>> getProjectById(
            @PathVariable("projectId") Long projectId
    ) {
        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        new ProjectDetailResponse(
                                projectId,"수면용사"," 자면서 강해지는 성장형 RPG 게임",
                                Map.of(Part.BACKEND, new MemberCount(0, 3),
                                        Part.FRONTEND, new MemberCount (0, 3),
                                        Part.DESIGN, new MemberCount(0, 3),
                                        Part.PM, new MemberCount(1, 1)
                                ),
                                ProjectStatus.IN_PROGRESS
                        )
                )
        );
    }


    @PostMapping
    public ResponseEntity<CommonResponse<ProjectDetailResponse>> createProject(
            @RequestBody ProjectRequest request
    ){
        Map<Part, Integer> maxCount = request.maxCount();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        CommonResponse.onSuccess(
                                new ProjectDetailResponse(
                                        0L, request.projectName(), request.description(),
                                        Map.of(Part.BACKEND, new MemberCount(0, maxCount.get(Part.BACKEND)),
                                                Part.FRONTEND, new MemberCount (0, maxCount.get(Part.FRONTEND)),
                                                Part.DESIGN, new MemberCount(0, maxCount.get(Part.DESIGN)),
                                                Part.PM, new MemberCount(1, maxCount.get(Part.PM))
                                        ),
                                        ProjectStatus.IN_PROGRESS
                                )
                        )
                );
    }



    @PatchMapping("/{projectId}")
    public ResponseEntity<CommonResponse<ProjectDetailResponse>> updateProject(
            @PathVariable Long projectId,
            @RequestBody ProjectRequest request
    ){

        Map<Part, Integer> maxCount = request.maxCount();

        return ResponseEntity.ok(
                CommonResponse.onSuccess(
                        new ProjectDetailResponse(
                                projectId,request.projectName(), request.description(),
                                Map.of(Part.BACKEND, new MemberCount(0, maxCount.get(Part.BACKEND)),
                                        Part.FRONTEND, new MemberCount (0, maxCount.get(Part.FRONTEND)),
                                        Part.DESIGN, new MemberCount(0, maxCount.get(Part.DESIGN)),
                                        Part.PM, new MemberCount(1, maxCount.get(Part.PM))
                                ),
                                ProjectStatus.IN_PROGRESS
                        )
                )
        );
    }


    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long projectId
    ){
        return ResponseEntity.noContent().build();
    }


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


    @PatchMapping("/{projectId}/applications/{applicationId}")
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
                                LocalDateTime.now().withNano(0),
                                request.status()
                        )
                )
        );
    }
}
