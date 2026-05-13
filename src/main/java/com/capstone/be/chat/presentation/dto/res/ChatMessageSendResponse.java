package com.capstone.be.chat.presentation.dto.res;

import java.time.LocalDateTime;

import com.capstone.be.chat.domain.enums.ChatType;

public record ChatMessageSendResponse(

        Long messageId,
        Long chatRoomId,
        Long senderId,
        String senderNickname,
        ChatType type,
        String content,
        LocalDateTime createdAt
        
) {}
