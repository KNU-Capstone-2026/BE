package com.capstone.be.chat.presentation;

import com.capstone.be.chat.presentation.dto.req.ChatRoomCreateRequest;
import com.capstone.be.chat.presentation.dto.res.ChatMessageListResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomCreateResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomParticipantResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomSummaryResponse;
import com.capstone.be.chat.domain.enums.ChatRoomType;
import com.capstone.be.chat.domain.enums.ChatType;
import com.capstone.be.global.api.response.CommonResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/chat")
public class ChatController {

    @PostMapping("/rooms")
    public ResponseEntity<CommonResponse<ChatRoomCreateResponse>> createChatRoom(
            @Valid @RequestBody ChatRoomCreateRequest request) {
        LocalDateTime now = LocalDateTime.now();
        ChatRoomCreateResponse response = new ChatRoomCreateResponse(
                1L,
                request.type(),
                request.roomName(),
                List.of(
                        new ChatRoomParticipantResponse(1L, "KRW"),
                        new ChatRoomParticipantResponse(2L, "KSH")
                ),
                now
        );
        return ResponseEntity.ok(CommonResponse.onSuccess(response));
    }

    @GetMapping("/rooms")
    public ResponseEntity<CommonResponse<List<ChatRoomSummaryResponse>>> getMyChatRooms() {
        LocalDateTime now = LocalDateTime.now();

        List<ChatRoomSummaryResponse> response = List.of(
                new ChatRoomSummaryResponse(
                        1L,
                        ChatRoomType.DM,
                        null,
                        "안녕하세요!",
                        101L,
                        now.minusMinutes(5),
                        2L,
                        List.of(
                                new ChatRoomParticipantResponse(1L, "KRW"),
                                new ChatRoomParticipantResponse(2L, "KSH")
                        )
                ),
                new ChatRoomSummaryResponse(
                        2L,
                        ChatRoomType.GROUP,
                        "캡스톤 회의방",
                        "회의 자료 올렸습니다.",
                        202L,
                        now.minusHours(1),
                        0L,
                        List.of(
                                new ChatRoomParticipantResponse(1L, "KRW"),
                                new ChatRoomParticipantResponse(2L, "KSH"),
                                new ChatRoomParticipantResponse(3L, "PJY")
                        )
                )
        );
        return ResponseEntity.ok(CommonResponse.onSuccess(response));
    }

    @GetMapping("/rooms/{chatRoomId}/messages")
    public ResponseEntity<CommonResponse<ChatMessageListResponse>> getChatMessages(
            @PathVariable Long chatRoomId,
            @RequestParam(required = false) Long lastReadMessageId
    ) {
        LocalDateTime now = LocalDateTime.now();

        List<ChatMessageResponse> messages = List.of(
                new ChatMessageResponse(
                        101L,
                        chatRoomId,
                        2L,
                        "LGH",
                        ChatType.TEXT,
                        "안녕하세요!",
                        now.minusMinutes(10),
                        false
                ),
                new ChatMessageResponse(
                        102L,
                        chatRoomId,
                        1L,
                        "PJY",
                        ChatType.TEXT,
                        "반갑습니다.",
                        now.minusMinutes(8),
                        true
                ),
                new ChatMessageResponse(
                        103L,
                        chatRoomId,
                        2L,
                        "KSH",
                        ChatType.FILE,
                        "meeting-notes.pdf",
                        now.minusMinutes(3),
                        false
                )
        );

        ChatMessageListResponse response = new ChatMessageListResponse(
                chatRoomId,
                lastReadMessageId,
                103L,
                true,
                messages
        );

        return ResponseEntity.ok(CommonResponse.onSuccess(response));
    }
}
