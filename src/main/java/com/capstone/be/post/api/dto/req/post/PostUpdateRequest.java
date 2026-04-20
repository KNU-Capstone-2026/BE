package com.capstone.be.post.api.dto.req.post;

import java.util.List;

public record PostUpdateRequest(
        String title,
        String content,
        String image,
        String code,
        List<String> tags
) {}