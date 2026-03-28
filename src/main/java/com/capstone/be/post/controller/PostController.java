package com.capstone.be.post.controller;

import com.capstone.be.global.api.response.CommonResponse;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.post.dto.req.comment.CommentCreateReqDTO;
import com.capstone.be.post.dto.req.comment.CommentUpdateReqDTO;
import com.capstone.be.post.dto.req.post.PostCreateReqDTO;
import com.capstone.be.post.dto.req.post.PostShareReqDTO;
import com.capstone.be.post.dto.req.post.PostUpdateReqDTO;
import com.capstone.be.post.dto.res.comment.CommentCreateResDTO;
import com.capstone.be.post.dto.res.comment.CommentDeleteResDTO;
import com.capstone.be.post.dto.res.comment.CommentUpdateResDTO;
import com.capstone.be.post.dto.res.post.*;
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
    public ResponseEntity<CommonResponse<PostCreateResDTO>> createPost(
            @RequestBody PostCreateReqDTO postCreateReqDTO
    ) {
        PostCreateResDTO result = new PostCreateResDTO(1L);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 조회", description = "userId, category 조건으로 게시글을 조회합니다.")
    @GetMapping
    public ResponseEntity<CommonResponse<PageResponse<PostListResDTO>>> getPosts(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        List<PostListResDTO> posts = List.of(
                new PostListResDTO(
                        1L,
                        "게시글 제목1",
                        "게시글 내용 미리보기1",
                        userId != null ? "user_" + userId : "작성자1",
                        category != null ? category : "BACKEND",
                        5,
                        3,
                        LocalDateTime.now()
                ),
                new PostListResDTO(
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

        Page<PostListResDTO> postPage = new PageImpl<>(
                posts,
                PageRequest.of(page, size),
                posts.size()
        );

        // post -> postdetailDTO 변환
        PageResponse<PostListResDTO> result = PageResponse.of(postPage, post -> post);

        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }


    @Operation(summary = "게시물 상세 조회", description = "게시물 ID로 상세 정보를 조회합니다.")
    @GetMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostDetailResDTO>> getPostDetail(
            @Parameter(description = "게시물 ID", example = "1")
            @PathVariable Long postId
    ) {
        PostDetailResDTO result = new PostDetailResDTO(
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
    public ResponseEntity<CommonResponse<PostUpdateResDTO>> updatePost(
            @PathVariable Long postId,
            @RequestBody PostUpdateReqDTO postUpdateReqDTO
    ) {
        PostUpdateResDTO result = new PostUpdateResDTO(postId);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 삭제", description = "게시물 삭제 api")
    @DeleteMapping("/{postId}")
    public ResponseEntity<CommonResponse<PostDeleteResDTO>> deletePost(
            @PathVariable Long postId
    ) {
        PostDeleteResDTO result = new PostDeleteResDTO(postId);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 좋아요", description = "게시물 좋아요 api")
    @PostMapping("/{postId}/likes")
    public ResponseEntity<CommonResponse<PostLikeResDTO>> likePost(
            @PathVariable Long postId
    ) {
        PostLikeResDTO result = new PostLikeResDTO(postId, true, 6);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 좋아요 취소", description = "게시물 좋아요 취소 api")
    @DeleteMapping("/{postId}/likes")
    public ResponseEntity<CommonResponse<PostLikeResDTO>> unlikePost(
            @PathVariable Long postId
    ) {
        PostLikeResDTO result = new PostLikeResDTO(postId, false, 5);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "게시물 공유", description = "게시물을 채팅방으로 공유합니다.")
    @PostMapping("/{postId}/shares")
    public ResponseEntity<CommonResponse<PostShareResDTO>> sharePost(
            @PathVariable Long postId,
            @RequestBody PostShareReqDTO postShareReqDTO
    ) {
        PostShareResDTO result = new PostShareResDTO(
                postId,
                postShareReqDTO.chatRoomId(),
                true
        );
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }

    @Operation(summary = "댓글 작성", description = "댓글 작성 api")
    @PostMapping("/{postId}/comments")
    public ResponseEntity<CommonResponse<CommentCreateResDTO>> createComment(
            @PathVariable Long postId,
            @RequestBody CommentCreateReqDTO commentCreateReqDTO
    ) {
        CommentCreateResDTO result = new CommentCreateResDTO(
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
    public ResponseEntity<CommonResponse<CommentUpdateResDTO>> updateComment(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestBody CommentUpdateReqDTO commentUpdateReqDTO
    ) {
        CommentUpdateResDTO result = new CommentUpdateResDTO(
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
    public ResponseEntity<CommonResponse<CommentDeleteResDTO>> deleteComment(
            @PathVariable Long postId,
            @PathVariable Long commentId
    ) {
        CommentDeleteResDTO result = new CommentDeleteResDTO(commentId, postId);
        return ResponseEntity.ok(CommonResponse.onSuccess(result));
    }
}
