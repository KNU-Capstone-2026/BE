package com.capstone.be.post.dto.req.comment;

public record CommentUpdateRequest(
        String content,
        String type
) {}