package com.capstone.be.post.api.dto.req.comment;

public record CommentUpdateRequest(
        String content,
        String type
) {}