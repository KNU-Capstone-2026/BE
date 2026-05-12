package com.capstone.be.post.service;

import com.capstone.be.global.api.error.domain.UserErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.global.api.response.PageResponse;
import com.capstone.be.post.api.dto.req.post.PostCreateRequest;
import com.capstone.be.post.api.dto.req.post.PostShareRequest;
import com.capstone.be.post.api.dto.req.post.PostUpdateRequest;
import com.capstone.be.post.api.dto.res.post.PostCreateResponse;
import com.capstone.be.post.api.dto.res.post.PostDeleteResponse;
import com.capstone.be.post.api.dto.res.post.PostDetailResponse;
import com.capstone.be.post.api.dto.res.post.PostLikeResponse;
import com.capstone.be.post.api.dto.res.post.PostListResponse;
import com.capstone.be.post.api.dto.res.post.PostShareResponse;
import com.capstone.be.post.api.dto.res.post.PostUpdateResponse;
import com.capstone.be.global.api.error.domain.PostErrorCode;
import com.capstone.be.post.entity.*;
import com.capstone.be.post.repository.CommentRepository;
import com.capstone.be.post.repository.LikeRepository;
import com.capstone.be.post.enums.TagName;
import com.capstone.be.post.repository.PostRepository;
import com.capstone.be.post.repository.PostTagRepository;
import com.capstone.be.post.repository.TagRepository;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.infrastructure.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserJpaRepository userJpaRepository;
    private final TagRepository tagRepository;
    private final PostTagRepository postTagRepository;
    private final CommentRepository commentRepository;
    private final LikeRepository likeRepository;

    @Override
    public PostCreateResponse createPost(Long loginUserId, PostCreateRequest request) {
        User user = getUser(loginUserId);

        Post post = Post.builder()
                .title(request.title())
                .content(request.content())
                .image(request.image())
                .code(request.code())
                .user(user)
                .build();

        Post savedPost = postRepository.save(post);
        saveTags(savedPost, request.tags());

        Long PostId = savedPost.getId();

        return PostCreateResponse.from(PostId);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<PostListResponse> getPosts(Long userId, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);

        Page<Post> postPage = (userId != null)
                ? postRepository.findByUserId(userId, pageable)
                : postRepository.findAll(pageable);

        return PageResponse.of(postPage, post -> PostListResponse.of(
                post,
                getTagNames(post.getId()),
                commentRepository.countByPostId(post.getId())
        ));
    }

    @Override
    @Transactional(readOnly = true)
    public PostDetailResponse getPostDetail(Long postId, Long loginUserId) {
        Post post = getPost(postId);

        List<String> tags = getTagNames(postId);
        List<Comment> commentList = commentRepository.findByPostIdOrderByCreatedAtAsc(postId);

        boolean liked = loginUserId != null &&
                likeRepository.existsByPostIdAndUserId(postId, loginUserId);

        return PostDetailResponse.of(post, tags, commentList, liked);
    }

    @Override
    public PostUpdateResponse updatePost(Long loginUserId, Long postId, PostUpdateRequest request) {
        Post post = getPost(postId);

        validatePostOwner(post, loginUserId);

        post.update(
                request.title(),
                request.content(),
                request.image(),
                request.code()
        );

        if (request.tags() != null) {
            postTagRepository.deleteByPostId(postId);
            saveTags(post, request.tags());
        }

        return PostUpdateResponse.from(post);
    }

    @Override
    public PostDeleteResponse deletePost(Long loginUserId, Long postId) {
        Post post = getPost(postId);

        validatePostOwner(post, loginUserId);

        likeRepository.deleteByPostId(postId);
        postTagRepository.deleteByPostId(postId);
        postRepository.delete(post);

        return PostDeleteResponse.from(postId);
    }

    @Override
    public PostLikeResponse likePost(Long loginUserId, Long postId) {
        User user = getUser(loginUserId);
        Post post = getPost(postId);

        validateNotAlreadyLiked(postId, loginUserId);

        Like like = Like.builder()
                .user(user)
                .post(post)
                .build();

        likeRepository.save(like);
        post.increaseLikes();

        return PostLikeResponse.of(post, true);
    }

    @Override
    public PostLikeResponse unlikePost(Long loginUserId, Long postId) {
        Post post = getPost(postId);

        Like like = getLike(postId, loginUserId);

        likeRepository.delete(like);
        post.decreaseLikes();

        return PostLikeResponse.of(post, false);
    }
    @Override
    public PostShareResponse sharePost(Long postId, PostShareRequest request) {
        return null;
    }

    private void saveTags(Post post, List<String> tagNames) {
        if (tagNames == null || tagNames.isEmpty()) {
            return;
        }

        List<String> normalizedTagNames = tagNames.stream()
                .filter(tag -> tag != null && !tag.isBlank())
                .map(String::trim)
                .map(String::toUpperCase)
                .distinct()
                .toList();

        for (String tagName : normalizedTagNames) {

            Tag tag = getTag(tagName);

            PostTag postTag = PostTag.builder()
                    .post(post)
                    .tag(tag)
                    .build();

            postTagRepository.save(postTag);
        }
    }

    private List<String> getTagNames(Long postId) {
        return postTagRepository.findByPostId(postId).stream()
                .map(postTag -> postTag.getTag().getTagName().name())
                .toList();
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

    private Like getLike(Long postId, Long userId) {
        return likeRepository.findByPostIdAndUserId(postId, userId)
                .orElseThrow(() -> new BusinessException(PostErrorCode.NOT_LIKED_POST));
    }

    private Tag getTag(String tagName) {
        TagName enumTagName = parseTagName(tagName);

        return tagRepository.findByTagName(enumTagName)
                .orElseThrow(() ->
                        new BusinessException(PostErrorCode.INVALID_TAG)
                );
    }

    private TagName parseTagName(String tagName) {
        try {
            return TagName.valueOf(tagName);
        } catch (IllegalArgumentException e) {
            throw new BusinessException(PostErrorCode.INVALID_TAG);
        }
    }

//  =======================
//  ====     VALID     ====
//  =======================

    private void validatePostOwner(Post post, Long loginUserId) {
        if (!post.getUser().getId().equals(loginUserId)) {
            throw new BusinessException(PostErrorCode.NOT_POST_OWNER);
        }
    }

    private void validateNotAlreadyLiked(Long postId, Long loginUserId) {
        if (likeRepository.existsByPostIdAndUserId(postId, loginUserId)) {
            throw new BusinessException(PostErrorCode.ALREADY_LIKED_POST);
        }
    }
}