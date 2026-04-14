package com.capstone.be.post.service;

import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.post.api.dto.req.post.PostCreateRequest;
import com.capstone.be.post.api.dto.req.post.PostShareRequest;
import com.capstone.be.post.api.dto.req.post.PostUpdateRequest;
import com.capstone.be.post.api.dto.res.post.*;
import com.capstone.be.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;

    @Override
    public PostCreateResponse createPost(PostCreateRequest request){
        return null;
    }

    @Override
    public PageResponse<PostListResponse> getPosts(Long userId, String category, int page, int size){
        return null;
    }

    @Override
    public PostDetailResponse getPostDetail(Long postId){
        return null;
    }

    @Override
    public PostUpdateResponse updatePost(Long postId, PostUpdateRequest request){
        return null;
    }

    @Override
    public PostDeleteResponse deletePost(Long postId){
        return null;
    }

    @Override
    public PostLikeResponse likePost(Long postId){
        return null;
    }

    @Override
    public PostLikeResponse unlikePost(Long postId){
        return null;
    }

    @Override
    public PostShareResponse sharePost(Long postId, PostShareRequest request) {
        return null;
    }
}
