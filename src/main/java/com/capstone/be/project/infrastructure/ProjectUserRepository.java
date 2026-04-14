package com.capstone.be.project.infrastructure;

import com.capstone.be.project.domain.ProjectUser;
import com.capstone.be.user.domain.enums.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectUserRepository extends JpaRepository<ProjectUser, Long> {

    long countByProjectIdAndPart(Long projectId, Part part);

    void deleteByProjectId(Long projectId);

}
