package com.capstone.be.chat.presentation.dto.res;

import java.time.LocalDateTime;
import java.util.List;

import com.capstone.be.chat.domain.enums.ChatRoomType;

public record ChatRoomSummaryResponse(

        Long chatRoomId,
        ChatRoomType type,
        String roomName,
        String lastMessage,
        Long lastMessageId,
        LocalDateTime lastMessageAt,
        Long unreadCount,
        List<ChatRoomParticipantResponse> participants
        
) {}
