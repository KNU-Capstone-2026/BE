package com.capstone.be.chat.dto.req;

import com.capstone.be.chat.enums.ChatRoomType;

import java.util.List;

public record ChatRoomCreateRequest(

        ChatRoomType type,
        String roomName,
        List<Long> userIds

) {}
