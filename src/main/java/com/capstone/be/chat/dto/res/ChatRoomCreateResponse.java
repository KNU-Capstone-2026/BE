package com.capstone.be.chat.dto.res;

import com.capstone.be.chat.enums.ChatRoomType;

import java.time.LocalDateTime;
import java.util.List;

public record ChatRoomCreateResponse(

        Long chatRoomId,
        ChatRoomType type,
        String roomName,
        List<ChatRoomParticipantResponse> participants,
        LocalDateTime createdAt
        
) {}
