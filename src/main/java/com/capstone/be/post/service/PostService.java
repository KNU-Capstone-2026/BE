package com.capstone.be.post.service;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.post.api.dto.req.post.PostCreateRequest;
import com.capstone.be.post.api.dto.req.post.PostShareRequest;
import com.capstone.be.post.api.dto.req.post.PostUpdateRequest;
import com.capstone.be.post.api.dto.res.post.*;

public interface PostService {
    PostCreateResponse createPost(Long loginUserId, PostCreateRequest request);
    PageResponse<PostListResponse> getPosts(Long userId, int page, int size);
    PostDetailResponse getPostDetail(Long postId, Long loginUserId);
    PostUpdateResponse updatePost(Long loginUserId, Long postId, PostUpdateRequest request);
    PostDeleteResponse deletePost(Long loginUserId, Long postId);
    PostLikeResponse likePost(Long loginUserId, Long postId);
    PostLikeResponse unlikePost(Long loginUserId, Long postId);
    PostShareResponse sharePost(Long postId, PostShareRequest request);
}