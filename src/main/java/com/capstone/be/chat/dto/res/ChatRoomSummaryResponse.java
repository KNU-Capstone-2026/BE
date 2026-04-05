package com.capstone.be.chat.dto.res;

import com.capstone.be.chat.enums.ChatRoomType;

import java.time.LocalDateTime;
import java.util.List;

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
