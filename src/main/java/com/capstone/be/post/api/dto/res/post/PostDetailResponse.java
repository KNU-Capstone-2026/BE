package com.capstone.be.post.api.dto.res.post;

import com.capstone.be.post.entity.Comment;
import com.capstone.be.post.entity.Post;

import java.time.LocalDateTime;
import java.util.List;

public record PostDetailResponse(
        Long postId,
        String title,
        String content,
        String image,
        String code,
        Integer likeCount,
        Integer shareCount,
        Integer commentCount,
        Boolean liked,
        String writer,
        List<String> tags,
        List<CommentSummary> comments,
        LocalDateTime createdAt
) {
    public static PostDetailResponse of(
            Post post,
            List<String> tags,
            List<Comment> commentList,
            Boolean liked
    ) {
        List<CommentSummary> comments = commentList.stream()
                .map(CommentSummary::from)
                .toList();

        return new PostDetailResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getImage(),
                post.getCode(),
                post.getLikes(),
                post.getShares(),
                comments.size(),
                liked,
                post.getUser().getNickName(),
                tags,
                comments,
                post.getCreatedAt()
        );
    }

    public record CommentSummary(
            Long commentId,
            String content,
            String writer,
            LocalDateTime createdAt
    ) {
        public static CommentSummary from(Comment comment) {
            return new CommentSummary(
                    comment.getId(),
                    comment.getContent(),
                    comment.getUser().getNickName(),
                    comment.getCreatedAt()
            );
        }
    }
}