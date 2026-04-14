package com.capstone.be.project.presentation.dto.req;

import com.capstone.be.user.domain.enums.Part;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record ProjectRequest(

        @NotBlank
        String projectName,

        @NotBlank
        String description,

        @NotNull
        Map<Part, @Min(0) Integer> maxCount

) {
}
