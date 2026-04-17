package com.capstone.be.chat.presentation.dto.res;

import java.util.List;

public record ChatMessageListResponse(

        Long chatRoomId,
        Long requestedLastReadMessageId,
        Long latestMessageId,
        boolean hasNext,
        List<ChatMessageResponse> messages

) {}
