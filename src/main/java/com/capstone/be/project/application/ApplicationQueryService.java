package com.capstone.be.project.application;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.project.application.dto.command.GetAllApplicationCommand;
import com.capstone.be.project.application.dto.command.GetApplicationCommand;
import com.capstone.be.project.application.dto.result.ApplicationDetailResult;
import com.capstone.be.project.application.dto.result.ApplicationResult;
import com.capstone.be.project.domain.Application;


public interface ApplicationQueryService {
    PageResponse<ApplicationResult> getAllProjectApplications(GetAllApplicationCommand command);

    ApplicationDetailResult getProjectApplication(GetApplicationCommand command);

    Application getApplication(Long applicationId);
}
