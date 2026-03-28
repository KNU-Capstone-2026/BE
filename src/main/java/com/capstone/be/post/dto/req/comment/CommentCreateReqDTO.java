package com.capstone.be.post.dto.req.comment;

public record CommentCreateReqDTO(
        String content,
        String type
) {}