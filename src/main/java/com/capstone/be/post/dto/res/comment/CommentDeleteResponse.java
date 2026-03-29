package com.capstone.be.post.dto.res.comment;

public record CommentDeleteResponse(
        Long commentId,
        Long postId
) {}