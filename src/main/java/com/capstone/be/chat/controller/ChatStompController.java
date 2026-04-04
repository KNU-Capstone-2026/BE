package com.capstone.be.chat.controller;

import com.capstone.be.chat.dto.req.ChatMessageReadRequest;
import com.capstone.be.chat.dto.req.ChatMessageSendRequest;
import com.capstone.be.chat.dto.res.ChatMessageReadResponse;
import com.capstone.be.chat.dto.res.ChatMessageSendResponse;
import com.capstone.be.chat.enums.ChatType;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class ChatStompController {

    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/app/chat.send")
    public void sendMessage(@Valid ChatMessageSendRequest request) {
        ChatMessageSendResponse response = new ChatMessageSendResponse(
                1000L,
                request.chatRoomId(),
                request.userId(),
                "KRW",
                request.type() == null ? ChatType.TEXT : request.type(),
                request.content(),
                LocalDateTime.now()
        );

        messagingTemplate.convertAndSend(
                "/topic/chat/rooms/" + request.chatRoomId(),
                response
        );
    }

    @MessageMapping("/app/chat.read")
    public void readMessage(@Valid ChatMessageReadRequest request) {
        ChatMessageReadResponse response = new ChatMessageReadResponse(
                request.chatRoomId(),
                request.userId(),
                request.lastReadMessageId(),
                LocalDateTime.now()
        );

        messagingTemplate.convertAndSend(
                "/topic/chat/rooms/" + request.chatRoomId() + "/read",
                response
        );
    }
}
