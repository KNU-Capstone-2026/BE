package com.capstone.be.chat.application;

import com.capstone.be.chat.presentation.dto.res.ChatMessageListResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomParticipantResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomSummaryResponse;
import com.capstone.be.chat.domain.Chat;
import com.capstone.be.chat.domain.ChatRoom;
import com.capstone.be.chat.domain.ChatRoomUser;
import com.capstone.be.global.api.error.domain.ChatErrorCode;
import com.capstone.be.chat.infrastructure.ChatRepository;
import com.capstone.be.chat.infrastructure.ChatRoomRepository;
import com.capstone.be.chat.infrastructure.ChatRoomUserRepository;
import com.capstone.be.global.api.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChatQueryServiceImpl implements ChatQueryService {

    private static final int MESSAGE_PAGE_SIZE = 50;

    private final ChatRoomRepository chatRoomRepository;
    private final ChatRoomUserRepository chatRoomUserRepository;
    private final ChatRepository chatRepository;

    @Override
    public List<ChatRoomSummaryResponse> getMyChatRooms(Long userId) {

        List<ChatRoomUser> chatRoomUsers = chatRoomUserRepository.findAllByUserId(userId);

        return chatRoomUsers.stream()
                .map(ChatRoomUser::getChatRoom)
                .distinct()
                .map(chatRoom -> toChatRoomSummaryResponse(chatRoom, userId))
                .sorted(Comparator.comparing(
                        ChatRoomSummaryResponse::lastMessageAt,
                        Comparator.nullsLast(Comparator.reverseOrder())
                ))
                .toList();
    }

    @Override
    public ChatMessageListResponse getChatMessages(Long chatRoomId, Long lastReadMessageId, Long userId) {

        validateParticipant(chatRoomId, userId);
        getChatRoom(chatRoomId);

        List<Chat> chats = lastReadMessageId == null
                ? chatRepository.findTop50ByChatRoomIdOrderByIdDesc(chatRoomId)
                : chatRepository.findTop50ByChatRoomIdAndIdLessThanOrderByIdDesc(chatRoomId, lastReadMessageId);

        List<ChatMessageResponse> messages = chats.stream()
                .sorted(Comparator.comparing(Chat::getId))
                .map(chat -> new ChatMessageResponse(
                        chat.getId(),
                        chat.getChatRoom().getId(),
                        chat.getUser().getId(),
                        chat.getUser().getNickName(),
                        chat.getType(),
                        chat.getContent(),
                        chat.getCreatedAt(),
                        chat.getUser().getId().equals(userId)
                ))
                .toList();

        Long latestMessageId = chatRepository.findTopByChatRoomIdOrderByIdDesc(chatRoomId)
                .map(Chat::getId)
                .orElse(null);

        boolean hasNext = !chats.isEmpty()
                && chatRepository.existsByChatRoomIdAndIdLessThan(chatRoomId, chats.get(chats.size() - 1).getId());

        return new ChatMessageListResponse(
                chatRoomId,
                lastReadMessageId,
                latestMessageId,
                hasNext,
                messages
        );
    }

    private ChatRoomSummaryResponse toChatRoomSummaryResponse(ChatRoom chatRoom, Long userId) {

        Chat lastChat = chatRepository.findTopByChatRoomIdOrderByIdDesc(chatRoom.getId()).orElse(null);

        List<ChatRoomParticipantResponse> participants = chatRoomUserRepository.findAllByChatRoomId(chatRoom.getId()).stream()
                .map(chatRoomUser -> new ChatRoomParticipantResponse(
                        chatRoomUser.getUser().getId(),
                        chatRoomUser.getUser().getNickName()
                ))
                .toList();

        ChatRoomUser me = chatRoomUserRepository.findByChatRoomIdAndUserId(chatRoom.getId(), userId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.NOT_FOUND_CHAT_ROOM_USER));

        Long unreadCount = getUnreadCount(chatRoom.getId(), userId, me.getLastReadMessageId());

        return new ChatRoomSummaryResponse(
                chatRoom.getId(),
                chatRoom.getType(),
                chatRoom.getRoomName(),
                lastChat == null ? null : lastChat.getContent(),
                lastChat == null ? null : lastChat.getId(),
                lastChat == null ? null : lastChat.getCreatedAt(),
                unreadCount,
                participants
        );
    }

    private Long getUnreadCount(Long chatRoomId, Long userId, Long lastReadMessageId) {
        if (lastReadMessageId == null) {
            return chatRepository.countByChatRoomIdAndUserIdNot(chatRoomId, userId);
        }
        return chatRepository.countByChatRoomIdAndIdGreaterThanAndUserIdNot(chatRoomId, lastReadMessageId, userId);
    }

    private ChatRoom getChatRoom(Long chatRoomId) {
        return chatRoomRepository.findById(chatRoomId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.NOT_FOUND_CHAT_ROOM));
    }

    private void validateParticipant(Long chatRoomId, Long userId) {
        boolean isParticipant = chatRoomUserRepository.existsByChatRoomIdAndUserId(chatRoomId, userId);
        if (!isParticipant) {
            throw new BusinessException(ChatErrorCode.FORBIDDEN_CHAT_ROOM);
        }
    }
}
