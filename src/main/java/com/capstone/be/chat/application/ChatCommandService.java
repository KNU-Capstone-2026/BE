package com.capstone.be.chat.application;

import com.capstone.be.chat.presentation.dto.req.ChatMessageReadRequest;
import com.capstone.be.chat.presentation.dto.req.ChatMessageSendRequest;
import com.capstone.be.chat.presentation.dto.req.ChatRoomCreateRequest;
import com.capstone.be.chat.presentation.dto.res.ChatMessageReadResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageSendResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomCreateResponse;

public interface ChatCommandService {

    ChatRoomCreateResponse createChatRoom(ChatRoomCreateRequest request, Long userId);

    ChatMessageSendResponse sendMessage(ChatMessageSendRequest request, Long userId);

    ChatMessageReadResponse readMessage(ChatMessageReadRequest request, Long userId);
}
