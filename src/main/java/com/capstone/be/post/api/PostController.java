package com.capstone.be.post.api;

import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.post.api.dto.req.comment.CommentCreateRequest;
import com.capstone.be.post.api.dto.req.comment.CommentUpdateRequest;
import com.capstone.be.post.api.dto.req.post.PostCreateRequest;
import com.capstone.be.post.api.dto.req.post.PostShareRequest;
import com.capstone.be.post.api.dto.req.post.PostUpdateRequest;
import com.capstone.be.post.api.dto.res.comment.CommentCreateResponse;
import com.capstone.be.post.api.dto.res.comment.CommentDeleteResponse;
import com.capstone.be.post.api.dto.res.comment.CommentUpdateResponse;
import com.capstone.be.post.api.dto.res.post.*;
import com.capstone.be.post.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    @Operation(summary = "게시물 작성", description = "게시물 작성 api")
    @PostMapping
    public ResponseEntity<CommonResponse<PostCreateResponse>> createPost(
            @AuthenticationPrincipal Long loginUserId,
            @RequestBody PostCreateRequest request
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.createPost(loginUserId, request)
        ));
    }

    @Operation(summary = "게시물 조회", description = "userId 조건으로 게시글을 조회합니다.")
    @GetMapping
    public ResponseEntity<CommonResponse<PageResponse<PostListResponse>>> getPosts(
            @RequestParam(required = false) Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.getPosts(userId, page, size)
        ));
    }

    @Operation(summary = "게시물 상세 조회", description = "게시물 ID로 상세 정보를 조회합니다.")
    @GetMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostDetailResponse>> getPostDetail(
            @AuthenticationPrincipal Long loginUserId,
            @PathVariable Long postId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.getPostDetail(postId, loginUserId)
        ));
    }

    @Operation(summary = "게시물 수정", description = "게시물 수정 api")
    @PatchMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostUpdateResponse>> updatePost(
            @AuthenticationPrincipal Long loginUserId,
            @PathVariable Long postId,
            @RequestBody PostUpdateRequest request
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.updatePost(loginUserId, postId, request)
        ));
    }

    @Operation(summary = "게시물 삭제", description = "게시물 삭제 api")
    @DeleteMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostDeleteResponse>> deletePost(
            @AuthenticationPrincipal Long loginUserId,
            @PathVariable Long postId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.deletePost(loginUserId, postId)
        ));
    }

    @Operation(summary = "게시물 좋아요", description = "게시물 좋아요 api")
    @PostMapping("/{postId}/likes")
    public ResponseEntity<CommonResponse<PostLikeResponse>> likePost(
            @AuthenticationPrincipal Long loginUserId,
            @PathVariable Long postId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.likePost(loginUserId, postId)
        ));
    }

    @Operation(summary = "게시물 좋아요 취소", description = "게시물 좋아요 취소 api")
    @DeleteMapping("/{postId}/likes")
    public ResponseEntity<CommonResponse<PostLikeResponse>> unlikePost(
            @AuthenticationPrincipal Long loginUserId,
            @PathVariable Long postId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.unlikePost(loginUserId, postId)
        ));
    }

    @Operation(summary = "게시물 공유", description = "게시물을 채팅방으로 공유합니다.")
    @PostMapping("/{postId}/shares")
    public ResponseEntity<CommonResponse<PostShareResponse>> sharePost(
            @PathVariable Long postId,
            @RequestBody PostShareRequest request
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                postService.sharePost(postId, request)
        ));
    }

    @Operation(summary = "댓글 작성", description = "댓글 작성 api")
    @PostMapping("/{postId}/comments")
    public ResponseEntity<CommonResponse<CommentCreateResponse>> createComment(
            @PathVariable Long postId,
            @RequestBody CommentCreateRequest commentCreateReqDTO
    ) {
        CommentCreateResponse result = new CommentCreateResponse(
                1L,
                postId,
                commentCreateReqDTO.content(),
                commentCreateReqDTO.type(),
                "작성자",
                LocalDateTime.now()
        );
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "댓글 수정", description = "댓글 수정 api")
    @PatchMapping("/{postId}/comments/{commentId}")
    public ResponseEntity<CommonResponse<CommentUpdateResponse>> updateComment(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestBody CommentUpdateRequest commentUpdateReqDTO
    ) {
        CommentUpdateResponse result = new CommentUpdateResponse(
                commentId,
                postId,
                commentUpdateReqDTO.content(),
                commentUpdateReqDTO.type(),
                LocalDateTime.now()
        );
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "댓글 삭제", description = "댓글 삭제 api")
    @DeleteMapping("/{postId}/comments/{commentId}")
    public ResponseEntity<CommonResponse<CommentDeleteResponse>> deleteComment(
            @PathVariable Long postId,
            @PathVariable Long commentId
    ) {
        CommentDeleteResponse result = new CommentDeleteResponse(commentId, postId);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }
}