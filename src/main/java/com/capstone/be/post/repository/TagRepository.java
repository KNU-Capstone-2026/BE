package com.capstone.be.post.repository;

import com.capstone.be.post.entity.Tag;
import com.capstone.be.post.enums.TagName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {

    Optional<Tag> findByTagName(TagName tagName);

}