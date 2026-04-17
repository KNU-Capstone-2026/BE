package com.capstone.be.chat.presentation;

import com.capstone.be.chat.application.ChatService;
import com.capstone.be.chat.presentation.dto.req.ChatRoomCreateRequest;
import com.capstone.be.chat.presentation.dto.res.ChatMessageListResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomCreateResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomSummaryResponse;
import com.capstone.be.global.api.response.CommonResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/rooms")
    public ResponseEntity<CommonResponse<ChatRoomCreateResponse>> createChatRoom(
            @Valid @RequestBody ChatRoomCreateRequest request,
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CommonResponse.onSuccess(
                        chatService.createChatRoom(request, userId)
                ));
    }

    @GetMapping("/rooms")
    public ResponseEntity<CommonResponse<List<ChatRoomSummaryResponse>>> getMyChatRooms(
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                chatService.getMyChatRooms(userId)
        ));
    }

    @GetMapping("/rooms/{chatRoomId}/messages")
    public ResponseEntity<CommonResponse<ChatMessageListResponse>> getChatMessages(
            @PathVariable Long chatRoomId,
            @RequestParam(required = false) Long lastReadMessageId,
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                chatService.getChatMessages(chatRoomId, lastReadMessageId, userId)
        ));
    }
}
