package com.capstone.be.post.dto.req.comment;

public record CommentCreateRequest(
        String content,
        String type
) {}