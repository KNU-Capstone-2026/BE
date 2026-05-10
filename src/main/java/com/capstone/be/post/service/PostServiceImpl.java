package com.capstone.be.post.service;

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
import com.capstone.be.post.entity.Comment;
import com.capstone.be.post.repository.CommentRepository;
import com.capstone.be.post.repository.LikeRepository;
import com.capstone.be.post.entity.Post;
import com.capstone.be.post.entity.PostTag;
import com.capstone.be.post.entity.Tag;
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
        User user = userJpaRepository.findById(loginUserId)
                .orElseThrow(() -> new RuntimeException("존재하지 않는 사용자입니다."));

        Post post = Post.builder()
                .title(request.title())
                .content(request.content())
                .image(request.image())
                .code(request.code())
                .user(user)
                .build();

        Post savedPost = postRepository.save(post);
        saveTags(savedPost, request.tags());

        return new PostCreateResponse(savedPost.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<PostListResponse> getPosts(Long userId, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);

        Page<Post> postPage = (userId != null)
                ? postRepository.findByUserId(userId, pageable)
                : postRepository.findAll(pageable);

        return PageResponse.of(postPage, post -> new PostListResponse(
                post.getId(),
                post.getTitle(),
                makePreview(post.getContent()),
                post.getUser().getNickName(),
                getTagNames(post.getId()),
                post.getLikes(),
                0,
                post.getCreatedAt()
        ));
    }

    @Override
    @Transactional(readOnly = true)
    public PostDetailResponse getPostDetail(Long postId, Long loginUserId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("게시글이 없습니다."));

        List<String> tags = getTagNames(postId);
        List<Comment> commentList = commentRepository.findByPostIdOrderByCreatedAtAsc(postId);

        List<PostDetailResponse.CommentSummary> comments = commentList.stream()
                .map(comment -> new PostDetailResponse.CommentSummary(
                        comment.getId(),
                        comment.getContent(),
                        comment.getUser().getNickName(),
                        comment.getCreatedAt()
                ))
                .toList();
        boolean liked = false;
        if (loginUserId != null) {
            liked = likeRepository.existsByPostIdAndUserId(postId, loginUserId);
        }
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

    @Override
    public PostUpdateResponse updatePost(Long loginUserId, Long postId, PostUpdateRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("게시글이 없습니다."));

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

        return new PostUpdateResponse(post.getId());
    }

    @Override
    public PostDeleteResponse deletePost(Long loginUserId, Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("게시글이 없습니다."));

        validatePostOwner(post, loginUserId);

        postTagRepository.deleteByPostId(postId);
        postRepository.delete(post);

        return new PostDeleteResponse(postId);
    }

    @Override
    public PostLikeResponse likePost(Long loginUserId, Long postId) {
        return null;
    }

    @Override
    public PostLikeResponse unlikePost(Long loginUserId, Long postId) {
        return null;
    }

    @Override
    public PostShareResponse sharePost(Long postId, PostShareRequest request) {
        return null;
    }

    private void validatePostOwner(Post post, Long loginUserId) {
        if (!post.getUser().getId().equals(loginUserId)) {
            throw new RuntimeException("게시글 작성자만 수정/삭제할 수 있습니다.");
        }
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
            Tag tag = tagRepository.findByTagName(TagName.valueOf(tagName))
                    .orElseThrow(() -> new RuntimeException("존재하지 않는 태그입니다: " + tagName));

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

    private String makePreview(String content) {
        if (content == null || content.isBlank()) {
            return "";
        }
        return content.length() > 30 ? content.substring(0, 30) + "..." : content;
    }
}