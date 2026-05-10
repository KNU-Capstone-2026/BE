package com.capstone.be.post.api.dto.res.comment;

public record CommentDeleteResponse(
        Long commentId,
        Long postId
) {}