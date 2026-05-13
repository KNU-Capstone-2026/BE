package com.capstone.be.post.service;

import com.capstone.be.post.api.dto.req.comment.CommentCreateRequest;
import com.capstone.be.post.api.dto.req.comment.CommentUpdateRequest;
import com.capstone.be.post.api.dto.res.comment.CommentCreateResponse;
import com.capstone.be.post.api.dto.res.comment.CommentDeleteResponse;
import com.capstone.be.post.api.dto.res.comment.CommentUpdateResponse;

public interface CommentService {

    CommentCreateResponse createComment(Long loginUserId, Long postId, CommentCreateRequest request);

    CommentUpdateResponse updateComment(Long loginUserId, Long postId, Long commentId, CommentUpdateRequest request);

    CommentDeleteResponse deleteComment(Long loginUserId, Long postId, Long commentId);
}