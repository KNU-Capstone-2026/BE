package com.capstone.be.post.api.dto.res.post;

import com.capstone.be.post.entity.Post;

import java.time.LocalDateTime;
import java.util.List;

public record PostListResponse(
        Long postId,
        String title,
        String writer,
        List<String> tags,
        Integer likeCount,
        Integer commentCount,
        LocalDateTime createdAt
) {
    public static PostListResponse of(
            Post post,
            List<String> tags,
            Integer commentCount
    ) {
        return new PostListResponse(
                post.getId(),
                post.getTitle(),
                post.getUser().getNickName(),
                tags,
                post.getLikes(),
                commentCount,
                post.getCreatedAt()
        );
    }
}