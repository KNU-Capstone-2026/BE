package com.capstone.be.chat.application;

import com.capstone.be.chat.presentation.dto.res.ChatMessageListResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomSummaryResponse;

import java.util.List;

public interface ChatQueryService {

    List<ChatRoomSummaryResponse> getMyChatRooms(Long userId);

    ChatMessageListResponse getChatMessages(Long chatRoomId, Long lastReadMessageId, Long userId);
}
