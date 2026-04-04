package com.capstone.be.chat.dto.res;

import com.capstone.be.chat.enums.ChatType;

import java.time.LocalDateTime;

public record ChatMessageSendResponse(

        Long messageId,
        Long chatRoomId,
        Long senderId,
        String senderNickname,
        ChatType type,
        String content,
        LocalDateTime createdAt
        
) {}
