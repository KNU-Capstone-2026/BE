package com.capstone.be.chat.dto.req;


public record ChatMessageReadRequest(
        
        Long chatRoomId,
        Long userId,
        Long lastReadMessageId

) {}
