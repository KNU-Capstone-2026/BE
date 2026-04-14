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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class PostController {

    @Operation(summary = "게시물 작성",description = "게시물 작성 api")
    @PostMapping
    public ResponseEntity<CommonResponse<PostCreateResponse>> createPost(
            @RequestBody PostCreateRequest postCreateReqDTO
    ) {
        PostCreateResponse result = new PostCreateResponse(1L);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 조회", description = "userId, category 조건으로 게시글을 조회합니다.")
    @GetMapping
    public ResponseEntity<CommonResponse<PageResponse<PostListResponse>>> getPosts(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        List<PostListResponse> posts = List.of(
                new PostListResponse(
                        1L,
                        "게시글 제목1",
                        "게시글 내용 미리보기1",
                        userId != null ? "user_" + userId : "작성자1",
                        category != null ? category : "BACKEND",
                        5,
                        3,
                        LocalDateTime.now()
                ),
                new PostListResponse(
                        2L,
                        "게시글 제목2",
                        "게시글 내용 미리보기2",
                        userId != null ? "user_" + userId : "작성자2",
                        category != null ? category : "AI",
                        7,
                        1,
                        LocalDateTime.now()
                )
        );

        Page<PostListResponse> postPage = new PageImpl<>(
                posts,
                PageRequest.of(page, size),
                posts.size()
        );

        // post -> postdetailDTO 변환
        PageResponse<PostListResponse> result = PageResponse.of(postPage, post -> post);

        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }


    @Operation(summary = "게시물 상세 조회", description = "게시물 ID로 상세 정보를 조회합니다.")
    @GetMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostDetailResponse>> getPostDetail(
            @Parameter(description = "게시물 ID", example = "1")
            @PathVariable Long postId
    ) {
        PostDetailResponse result = new PostDetailResponse(
                postId,
                "게시글 제목",
                "게시글 상세 내용입니다.",
                "image Link",
                "code",
                5,
                15,
                3,
                false,
                "작성자",
                List.of("tag1","tag2"),
                List.of("comment1","comment2"),
                LocalDateTime.now()
        );
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 수정",description = "게시물 수정 api")
    @PatchMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostUpdateResponse>> updatePost(
            @PathVariable Long postId,
            @RequestBody PostUpdateRequest postUpdateReqDTO
    ) {
        PostUpdateResponse result = new PostUpdateResponse(postId);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 삭제", description = "게시물 삭제 api")
    @DeleteMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostDeleteResponse>> deletePost(
            @PathVariable Long postId
    ) {
        PostDeleteResponse result = new PostDeleteResponse(postId);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 좋아요", description = "게시물 좋아요 api")
    @PostMapping("/{postId}/likes")
    public ResponseEntity<CommonResponse<PostLikeResponse>> likePost(
            @PathVariable Long postId
    ) {
        PostLikeResponse result = new PostLikeResponse(postId, true, 6);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 좋아요 취소", description = "게시물 좋아요 취소 api")
    @DeleteMapping("/{postId}/likes")
    public ResponseEntity<CommonResponse<PostLikeResponse>> unlikePost(
            @PathVariable Long postId
    ) {
        PostLikeResponse result = new PostLikeResponse(postId, false, 5);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 공유", description = "게시물을 채팅방으로 공유합니다.")
    @PostMapping("/{postId}/shares")
    public ResponseEntity<CommonResponse<PostShareResponse>> sharePost(
            @PathVariable Long postId,
            @RequestBody PostShareRequest postShareReqDTO
    ) {
        PostShareResponse result = new PostShareResponse(
                postId,
                postShareReqDTO.chatRoomId(),
                true
        );
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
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
