package com.capstone.be.chat.presentation.dto.req;

import com.capstone.be.chat.domain.enums.ChatType;

public record ChatMessageSendRequest(

        Long chatRoomId,
        Long userId,
        ChatType type,
        String content

) {}
