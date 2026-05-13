package com.capstone.be.chat.presentation.dto.req;


public record ChatMessageReadRequest(
        
        Long chatRoomId,
        Long userId,
        Long lastReadMessageId

) {}
