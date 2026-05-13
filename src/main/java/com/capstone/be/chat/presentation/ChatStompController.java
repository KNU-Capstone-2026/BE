package com.capstone.be.chat.presentation;

import com.capstone.be.chat.application.ChatCommandService;
import com.capstone.be.chat.presentation.dto.req.ChatMessageReadRequest;
import com.capstone.be.chat.presentation.dto.req.ChatMessageSendRequest;
import com.capstone.be.chat.presentation.dto.res.ChatMessageReadResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageSendResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatStompController {

    private final ChatCommandService chatCommandService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.send")
    public void sendMessage(
            ChatMessageSendRequest request,
            @AuthenticationPrincipal Long userId
    ) {
        ChatMessageSendResponse response = chatCommandService.sendMessage(request, userId);
        messagingTemplate.convertAndSend("/topic/chat/rooms/" + response.chatRoomId(), response);
    }

    @MessageMapping("/chat.read")
    public void readMessage(
            ChatMessageReadRequest request,
            @AuthenticationPrincipal Long userId
    ) {
        ChatMessageReadResponse response = chatCommandService.readMessage(request, userId);
        messagingTemplate.convertAndSend("/topic/chat/rooms/" + response.chatRoomId() + "/read", response);
    }
}
