package com.capstone.be.chat.presentation.dto.res;

import java.time.LocalDateTime;
import java.util.List;

import com.capstone.be.chat.domain.enums.ChatRoomType;

public record ChatRoomCreateResponse(

        Long chatRoomId,
        ChatRoomType type,
        String roomName,
        List<ChatRoomParticipantResponse> participants,
        LocalDateTime createdAt
        
) {}
