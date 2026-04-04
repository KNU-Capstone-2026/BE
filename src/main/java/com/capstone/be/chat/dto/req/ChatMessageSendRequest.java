package com.capstone.be.chat.dto.req;

import com.capstone.be.chat.enums.ChatType;

public record ChatMessageSendRequest(

        Long chatRoomId,
        Long userId,
        ChatType type,
        String content

) {}
