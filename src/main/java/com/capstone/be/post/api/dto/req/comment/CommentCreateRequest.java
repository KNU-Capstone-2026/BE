package com.capstone.be.post.api.dto.req.comment;

public record CommentCreateRequest(
        String content,
        String type
) {}