package com.capstone.be.post.service;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.post.api.dto.req.post.PostCreateRequest;
import com.capstone.be.post.api.dto.req.post.PostShareRequest;
import com.capstone.be.post.api.dto.req.post.PostUpdateRequest;
import com.capstone.be.post.api.dto.res.post.*;

public interface PostService {
    PostCreateResponse createPost(PostCreateRequest request);
    PageResponse<PostListResponse> getPosts(Long userId, String category, int page, int size);
    PostDetailResponse getPostDetail(Long postId);
    PostUpdateResponse updatePost(Long postId, PostUpdateRequest request);
    PostDeleteResponse deletePost(Long postId);
    PostLikeResponse likePost(Long postId);
    PostLikeResponse unlikePost(Long postId);
    PostShareResponse sharePost(Long postId, PostShareRequest request);
}