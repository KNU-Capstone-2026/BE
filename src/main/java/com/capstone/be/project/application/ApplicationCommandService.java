package com.capstone.be.project.application;

import com.capstone.be.project.application.dto.command.ApplicationStatusCommand;
import com.capstone.be.project.application.dto.command.CreateApplicationCommand;
import com.capstone.be.project.application.dto.command.DeleteApplicationCommand;
import com.capstone.be.project.application.dto.command.UpdateApplicationCommand;
import com.capstone.be.project.application.dto.result.ApplicationResult;
import com.capstone.be.project.application.dto.result.ApplicationStatusResult;

public interface ApplicationCommandService {
    ApplicationResult createProjectApplication(CreateApplicationCommand command);

    void deleteProjectApplication(DeleteApplicationCommand command);

    ApplicationResult updateProjectApplication(UpdateApplicationCommand command);

    ApplicationStatusResult updateProjectApplicationStatus(ApplicationStatusCommand command);
}
