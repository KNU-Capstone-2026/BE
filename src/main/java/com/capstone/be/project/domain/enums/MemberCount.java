package com.capstone.be.project.domain.enums;

import com.capstone.be.project.domain.Project;
import com.capstone.be.project.infrastructure.dto.PartMembers;
import com.capstone.be.user.domain.enums.Part;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record MemberCount (

        long max,
        long current

){
    public static Map<Part, MemberCount> toMap(Project project, List<PartMembers> currentMembers) {
        Map<Part, MemberCount> partMembersMap = new HashMap<>();

        for(Part part : Part.values()) {
            partMembersMap.put(part, new MemberCount(project.getMaxMemberByPart(part), 0));
        }

        for (PartMembers partMembers : currentMembers) {
            Part part = partMembers.part();
            partMembersMap.put(part, new MemberCount(project.getMaxMemberByPart(part), partMembers.members()));
        }

        return partMembersMap;
    }
}
