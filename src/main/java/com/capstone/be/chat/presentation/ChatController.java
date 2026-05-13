package com.capstone.be.chat.presentation;

import com.capstone.be.chat.application.ChatCommandService;
import com.capstone.be.chat.application.ChatQueryService;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/chat")
public class ChatController {

    private final ChatCommandService chatCommandService;
    private final ChatQueryService chatQueryService;

    @PostMapping("/rooms")
    public ResponseEntity<CommonResponse<ChatRoomCreateResponse>> createChatRoom(
            @Valid @RequestBody ChatRoomCreateRequest request,
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CommonResponse.onSuccess(chatCommandService.createChatRoom(request, userId)));
    }

    @GetMapping("/rooms")
    public ResponseEntity<CommonResponse<List<ChatRoomSummaryResponse>>> getMyChatRooms(
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(chatQueryService.getMyChatRooms(userId)));
    }

    @GetMapping("/rooms/{chatRoomId}/messages")
    public ResponseEntity<CommonResponse<ChatMessageListResponse>> getChatMessages(
            @PathVariable Long chatRoomId,
            @RequestParam(required = false) Long lastReadMessageId,
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(CommonResponse.onSuccess(
                chatQueryService.getChatMessages(chatRoomId, lastReadMessageId, userId)
        ));
    }
}
