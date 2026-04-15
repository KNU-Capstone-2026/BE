package com.capstone.be.project.infrastructure.dto;

import com.capstone.be.user.domain.enums.Part;

public record PartMembers(
        Part part,
        Long members
)
{}
