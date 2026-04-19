package com.capstone.be.project.infrastructure;

import com.capstone.be.project.domain.ProjectUser;
import com.capstone.be.project.domain.enums.ProjectRole;
import com.capstone.be.project.infrastructure.dto.PartMembers;
import com.capstone.be.user.domain.enums.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectUserRepository extends JpaRepository<ProjectUser, Long> {

    @Query("""
    SELECT new com.capstone.be.project.infrastructure.dto.PartMembers(pu.part, COUNT(pu))
    FROM ProjectUser pu
    WHERE pu.project.id = :projectId
    GROUP BY pu.part
    """)
    List<PartMembers> countGroupByProjectId(Long projectId);

    void deleteByProjectId(Long projectId);
    long countByProjectIdAndPart(Long projectId, Part part);

    boolean existsByProjectIdAndUserId(Long projectId, Long userId);

    boolean existsByProjectIdAndUserIdAndRole(Long projectId, Long userId, ProjectRole role);

}
