package com.capstone.be.post.dto.req.comment;

public record CommentUpdateReqDTO(
        String content,
        String type
) {}