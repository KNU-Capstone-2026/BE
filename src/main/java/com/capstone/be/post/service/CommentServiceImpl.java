package com.capstone.be.post.service;

import com.capstone.be.global.api.error.domain.PostErrorCode;
import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.post.api.dto.req.comment.CommentCreateRequest;
import com.capstone.be.post.api.dto.req.comment.CommentUpdateRequest;
import com.capstone.be.post.api.dto.res.comment.CommentCreateResponse;
import com.capstone.be.post.api.dto.res.comment.CommentDeleteResponse;
import com.capstone.be.post.api.dto.res.comment.CommentUpdateResponse;
import com.capstone.be.post.entity.Comment;
import com.capstone.be.post.entity.Post;
import com.capstone.be.post.repository.CommentRepository;
import com.capstone.be.post.repository.PostRepository;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.infrastructure.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserJpaRepository userJpaRepository;

    @Override
    public CommentCreateResponse createComment(
            Long loginUserId,
            Long postId,
            CommentCreateRequest request
    ) {
        User user = getUser(loginUserId);
        Post post = getPost(postId);

        Comment comment = Comment.builder()
                .user(user)
                .post(post)
                .content(request.content())
                .type(request.type())
                .build();

        Comment savedComment = commentRepository.save(comment);

        return new CommentCreateResponse(
                savedComment.getId(),
                post.getId(),
                savedComment.getContent(),
                savedComment.getType(),
                user.getNickName(),
                savedComment.getCreatedAt()
        );
    }

    @Override
    public CommentUpdateResponse updateComment(
            Long loginUserId,
            Long postId,
            Long commentId,
            CommentUpdateRequest request
    ) {
        Post post = getPost(postId);
        Comment comment = getComment(commentId);

        validateCommentInPost(comment, post);
        validateCommentOwner(comment, loginUserId);

        comment.update(request.content(), request.type());

        return new CommentUpdateResponse(
                comment.getId(),
                post.getId(),
                comment.getContent(),
                comment.getType(),
                comment.getUpdatedAt()
        );
    }

    @Override
    public CommentDeleteResponse deleteComment(
            Long loginUserId,
            Long postId,
            Long commentId
    ) {
        Post post = getPost(postId);
        Comment comment = getComment(commentId);

        validateCommentInPost(comment, post);
        validateCommentOwner(comment, loginUserId);

        commentRepository.delete(comment);

        return new CommentDeleteResponse(commentId, postId);
    }

    //  =======================
    //  ====    PRIVATE     ====
    //  =======================

    private User getUser(Long userId) {
        return userJpaRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(UserErrorCode.NOT_FOUND_USER));
    }

    private Post getPost(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(PostErrorCode.NOT_FOUND_POST));
    }

    private Comment getComment(Long commentId) {
        return commentRepository.findById(commentId)
                .orElseThrow(() -> new BusinessException(PostErrorCode.NOT_FOUND_COMMENT));
    }

    //  =======================
    //  ====     VALID     ====
    //  =======================

    private void validateCommentOwner(Comment comment, Long loginUserId) {
        if (!comment.getUser().getId().equals(loginUserId)) {
            throw new BusinessException(PostErrorCode.NOT_COMMENT_OWNER);
        }
    }

    private void validateCommentInPost(Comment comment, Post post) {
        if (!comment.getPost().getId().equals(post.getId())) {
            throw new BusinessException(PostErrorCode.NOT_FOUND_COMMENT);
        }
    }
}