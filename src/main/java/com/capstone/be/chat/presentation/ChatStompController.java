package com.capstone.be.chat.presentation;

import com.capstone.be.chat.application.ChatService;
import com.capstone.be.chat.presentation.dto.req.ChatMessageReadRequest;
import com.capstone.be.chat.presentation.dto.req.ChatMessageSendRequest;
import com.capstone.be.chat.presentation.dto.res.ChatMessageReadResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageSendResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatStompController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.send") // WebSocketConfig -> setApplicationDestinationPrefixes("/app")가 존재하므로, 실제 클라이언트 송신 주소는 그대로 /app/chat.send
    public void sendMessage(ChatMessageSendRequest request) {
        ChatMessageSendResponse response = chatService.sendMessage(request);

        messagingTemplate.convertAndSend(
                "/topic/chat/rooms/" + request.chatRoomId(),
                response
        );
    }

    @MessageMapping("/chat.read") // WebSocketConfig -> setApplicationDestinationPrefixes("/app")가 존재하므로, 실제 클라이언트 송신 주소는 그대로 /app/chat.read
    public void readMessage(ChatMessageReadRequest request) {
        ChatMessageReadResponse response = chatService.readMessage(request);

        messagingTemplate.convertAndSend(
                "/topic/chat/rooms/" + request.chatRoomId() + "/read",
                response
        );
    }
}
