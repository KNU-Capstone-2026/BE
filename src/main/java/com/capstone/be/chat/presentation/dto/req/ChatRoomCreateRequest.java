package com.capstone.be.chat.presentation.dto.req;

import java.util.List;

import com.capstone.be.chat.domain.enums.ChatRoomType;

public record ChatRoomCreateRequest(

        ChatRoomType type,
        String roomName,
        List<Long> userIds

) {}
