package com.capstone.be.post.service;

import com.capstone.be.post.api.dto.req.comment.CommentCreateRequest;
import com.capstone.be.post.api.dto.req.comment.CommentUpdateRequest;
import com.capstone.be.post.api.dto.res.comment.CommentCreateResponse;
import com.capstone.be.post.api.dto.res.comment.CommentDeleteResponse;
import com.capstone.be.post.api.dto.res.comment.CommentUpdateResponse;

public class CommentServiceImpl implements CommentService {
    @Override
    public CommentCreateResponse createComment(Long postId, CommentCreateRequest request){
        return null;
    }

    @Override
    public CommentUpdateResponse updateComment(Long postId, Long commentId, CommentUpdateRequest request){
        return null;
    }

    @Override
    public CommentDeleteResponse deleteComment(Long postId, Long commentId){
        return null;
    }
}
