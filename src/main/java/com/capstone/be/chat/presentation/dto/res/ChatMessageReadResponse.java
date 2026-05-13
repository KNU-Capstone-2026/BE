package com.capstone.be.chat.presentation.dto.res;

import java.time.LocalDateTime;

public record ChatMessageReadResponse(

        Long chatRoomId,
        Long userId,
        Long lastReadMessageId,
        LocalDateTime readAt

) {}
