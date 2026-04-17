package com.capstone.be.chat.application;

import com.capstone.be.chat.presentation.dto.req.ChatMessageReadRequest;
import com.capstone.be.chat.presentation.dto.req.ChatMessageSendRequest;
import com.capstone.be.chat.presentation.dto.req.ChatRoomCreateRequest;
import com.capstone.be.chat.presentation.dto.res.ChatMessageListResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageReadResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageSendResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomCreateResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomParticipantResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomSummaryResponse;
import com.capstone.be.chat.domain.Chat;
import com.capstone.be.chat.domain.ChatRoom;
import com.capstone.be.chat.domain.ChatRoomUser;
import com.capstone.be.chat.domain.enums.ChatRoomType;
import com.capstone.be.chat.domain.enums.ChatType;
import com.capstone.be.chat.domain.ChatErrorCode;
import com.capstone.be.chat.infrastructure.ChatRepository;
import com.capstone.be.chat.infrastructure.ChatRoomRepository;
import com.capstone.be.chat.infrastructure.ChatRoomUserRepository;
import com.capstone.be.global.api.error.domain.GeneralErrorCode;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ChatService {

    private static final int MESSAGE_PAGE_SIZE = 50;

    private final ChatRepository chatRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final ChatRoomUserRepository chatRoomUserRepository;
    private final UserRepository userRepository;

    @Transactional
    public ChatRoomCreateResponse createChatRoom(ChatRoomCreateRequest request, Long userId) {
        List<Long> participantIds = buildParticipantIds(request, userId);

        if (isDirectMessage(request.type())) {
            ChatRoom existingChatRoom = findExistingDmChatRoom(participantIds);
            if (existingChatRoom != null) {
                return toChatRoomCreateResponse(
                        existingChatRoom,
                        chatRoomUserRepository.findAllByChatRoomId(existingChatRoom.getId())
                );
            }
        }

        ChatRoom chatRoom = createChatRoomEntity(request);
        List<ChatRoomUser> savedChatRoomUsers = createChatRoomUsers(chatRoom, participantIds);

        return toChatRoomCreateResponse(chatRoom, savedChatRoomUsers);
    }

    @Transactional(readOnly = true)
    public List<ChatRoomSummaryResponse> getMyChatRooms(Long userId) {
        List<ChatRoomUser> myChatRooms = chatRoomUserRepository.findAllByUserId(userId);

        return myChatRooms.stream()
                .map(chatRoomUser -> toChatRoomSummaryResponse(chatRoomUser, userId))
                .sorted(Comparator.comparing(
                        ChatRoomSummaryResponse::lastMessageAt,
                        Comparator.nullsLast(Comparator.reverseOrder())
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public ChatMessageListResponse getChatMessages(Long chatRoomId, Long lastReadMessageId, Long userId) {
        validateParticipant(chatRoomId, userId);

        List<Chat> chats = getChats(chatRoomId, lastReadMessageId);
        List<ChatMessageResponse> messages = toChatMessageResponses(chats, userId);
        Long latestMessageId = getLatestMessageId(chatRoomId);
        boolean hasNext = hasNext(chats, messages);

        return new ChatMessageListResponse(
                chatRoomId,
                lastReadMessageId,
                latestMessageId,
                hasNext,
                messages
        );
    }

    @Transactional
    public ChatMessageSendResponse sendMessage(ChatMessageSendRequest request) {
        ChatRoom chatRoom = getChatRoom(request.chatRoomId());
        User user = getUser(request.userId());

        validateParticipant(chatRoom.getId(), user.getId());

        Chat chat = saveChat(chatRoom, user, request);
        return toChatMessageSendResponse(chat, user);
    }

    @Transactional
    public ChatMessageReadResponse readMessage(ChatMessageReadRequest request) {
        ChatRoomUser chatRoomUser = getChatRoomUser(request.chatRoomId(), request.userId());

        validateReadableMessage(request.lastReadMessageId());
        chatRoomUser.updateLastReadMessageId(request.lastReadMessageId());

        return new ChatMessageReadResponse(
                request.chatRoomId(),
                request.userId(),
                request.lastReadMessageId(),
                LocalDateTime.now()
        );
    }

    private List<Long> buildParticipantIds(ChatRoomCreateRequest request, Long userId) {
        validateChatRoomType(request.type());

        LinkedHashSet<Long> participantIds = new LinkedHashSet<>();
        participantIds.add(userId);

        if (request.userIds() != null) {
            participantIds.addAll(request.userIds());
        }

        validateParticipantCount(request.type(), participantIds);

        return new ArrayList<>(participantIds);
    }

    private void validateChatRoomType(ChatRoomType type) {
        if (type == null) {
            throw new BusinessException(ChatErrorCode.INVALID_CHAT_ROOM_TYPE);
        }
    }

    private void validateParticipantCount(ChatRoomType type, Set<Long> participantIds) {
        if (type == ChatRoomType.DM && participantIds.size() != 2) {
            throw new BusinessException(ChatErrorCode.INVALID_CHAT_ROOM_PARTICIPANTS);
        }

        if (type == ChatRoomType.GROUP && participantIds.size() < 2) {
            throw new BusinessException(ChatErrorCode.INVALID_CHAT_ROOM_PARTICIPANTS);
        }
    }

    private boolean isDirectMessage(ChatRoomType type) {
        return type == ChatRoomType.DM;
    }

    private ChatRoom createChatRoomEntity(ChatRoomCreateRequest request) {
        return chatRoomRepository.save(
                ChatRoom.builder()
                        .type(request.type())
                        .roomName(request.type() == ChatRoomType.GROUP ? request.roomName() : null)
                        .build()
        );
    }

    private List<ChatRoomUser> createChatRoomUsers(ChatRoom chatRoom, List<Long> participantIds) {
        List<ChatRoomUser> chatRoomUsers = new ArrayList<>();

        for (Long participantId : participantIds) {
            chatRoomUsers.add(createChatRoomUser(chatRoom, participantId));
        }

        return chatRoomUserRepository.saveAll(chatRoomUsers);
    }

    private ChatRoomUser createChatRoomUser(ChatRoom chatRoom, Long participantId) {
        User user = getUser(participantId);

        return ChatRoomUser.builder()
                .user(user)
                .chatRoom(chatRoom)
                .lastReadMessageId(0L)
                .build();
    }

    private ChatRoom findExistingDmChatRoom(List<Long> participantIds) {
        List<ChatRoomUser> chatRoomUsers =
                chatRoomUserRepository.findAllByChatRoomTypeAndUserIdIn(ChatRoomType.DM, participantIds);

        Map<Long, Set<Long>> roomParticipantMap = buildRoomParticipantMap(chatRoomUsers);
        Set<Long> targetParticipantIds = new HashSet<>(participantIds);

        for (Map.Entry<Long, Set<Long>> entry : roomParticipantMap.entrySet()) {
            if (entry.getValue().equals(targetParticipantIds)) {
                return chatRoomRepository.findById(entry.getKey()).orElse(null);
            }
        }

        return null;
    }

    private Map<Long, Set<Long>> buildRoomParticipantMap(List<ChatRoomUser> chatRoomUsers) {
        Map<Long, Set<Long>> roomParticipantMap = new HashMap<>();

        for (ChatRoomUser chatRoomUser : chatRoomUsers) {
            roomParticipantMap
                    .computeIfAbsent(chatRoomUser.getChatRoom().getId(), key -> new HashSet<>())
                    .add(chatRoomUser.getUser().getId());
        }

        return roomParticipantMap;
    }

    private List<Chat> getChats(Long chatRoomId, Long lastReadMessageId) {
        PageRequest pageable = PageRequest.of(0, MESSAGE_PAGE_SIZE);

        if (lastReadMessageId == null) {
            return chatRepository.findByChatRoomIdOrderByIdDesc(chatRoomId, pageable);
        }

        return chatRepository.findByChatRoomIdAndIdLessThanOrderByIdDesc(chatRoomId, lastReadMessageId, pageable);
    }

    private Long getLatestMessageId(Long chatRoomId) {
        return chatRepository.findTopByChatRoomIdOrderByIdDesc(chatRoomId)
                .map(Chat::getId)
                .orElse(null);
    }

    private boolean hasNext(List<Chat> chats, List<ChatMessageResponse> messages) {
        return chats.size() == MESSAGE_PAGE_SIZE
                && !messages.isEmpty()
                && messages.get(0).messageId() > 1;
    }

    private List<ChatMessageResponse> toChatMessageResponses(List<Chat> chats, Long userId) {
        return chats.stream()
                .sorted(Comparator.comparing(Chat::getId))
                .map(chat -> toChatMessageResponse(chat, userId))
                .toList();
    }

    private Chat saveChat(ChatRoom chatRoom, User user, ChatMessageSendRequest request) {
        return chatRepository.save(
                Chat.builder()
                        .chatRoom(chatRoom)
                        .user(user)
                        .type(resolveChatType(request.type()))
                        .content(request.content())
                        .build()
        );
    }

    private ChatType resolveChatType(ChatType type) {
        return type == null ? ChatType.TEXT : type;
    }

    private void validateReadableMessage(Long lastReadMessageId) {
        if (lastReadMessageId == null) {
            return;
        }

        chatRepository.findById(lastReadMessageId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.NOT_FOUND_MESSAGE));
    }

    private ChatRoomCreateResponse toChatRoomCreateResponse(ChatRoom chatRoom, List<ChatRoomUser> chatRoomUsers) {
        return new ChatRoomCreateResponse(
                chatRoom.getId(),
                chatRoom.getType(),
                chatRoom.getRoomName(),
                toParticipantResponses(chatRoomUsers),
                chatRoom.getCreatedAt()
        );
    }

    private ChatRoomSummaryResponse toChatRoomSummaryResponse(ChatRoomUser chatRoomUser, Long userId) {
        ChatRoom chatRoom = chatRoomUser.getChatRoom();
        List<ChatRoomUser> participants = chatRoomUserRepository.findAllByChatRoomId(chatRoom.getId());
        Optional<Chat> latestChat = chatRepository.findTopByChatRoomIdOrderByIdDesc(chatRoom.getId());
        Long unreadCount = getUnreadCount(chatRoom.getId(), chatRoomUser.getLastReadMessageId(), userId);

        return new ChatRoomSummaryResponse(
                chatRoom.getId(),
                chatRoom.getType(),
                resolveRoomName(chatRoom, participants, userId),
                latestChat.map(Chat::getContent).orElse(null),
                latestChat.map(Chat::getId).orElse(null),
                latestChat.map(Chat::getCreatedAt).orElse(null),
                unreadCount,
                toParticipantResponses(participants)
        );
    }

    private Long getUnreadCount(Long chatRoomId, Long lastReadMessageId, Long userId) {
        Optional<Chat> latestChat = chatRepository.findTopByChatRoomIdOrderByIdDesc(chatRoomId);

        if (latestChat.isEmpty()) {
            return 0L;
        }

        return chatRepository.countByChatRoomIdAndIdGreaterThanAndUserIdNot(
                chatRoomId,
                lastReadMessageId == null ? 0L : lastReadMessageId,
                userId
        );
    }

    private String resolveRoomName(ChatRoom chatRoom, List<ChatRoomUser> chatRoomUsers, Long userId) {
        if (chatRoom.getType() == ChatRoomType.GROUP) {
            return chatRoom.getRoomName();
        }

        return chatRoomUsers.stream()
                .map(ChatRoomUser::getUser)
                .filter(user -> !user.getId().equals(userId))
                .map(User::getNickName)
                .findFirst()
                .orElse(chatRoom.getRoomName());
    }

    private List<ChatRoomParticipantResponse> toParticipantResponses(List<ChatRoomUser> chatRoomUsers) {
        return chatRoomUsers.stream()
                .map(this::toParticipantResponse)
                .toList();
    }

    private ChatRoomParticipantResponse toParticipantResponse(ChatRoomUser chatRoomUser) {
        return new ChatRoomParticipantResponse(
                chatRoomUser.getUser().getId(),
                chatRoomUser.getUser().getNickName()
        );
    }

    private ChatMessageResponse toChatMessageResponse(Chat chat, Long userId) {
        return new ChatMessageResponse(
                chat.getId(),
                chat.getChatRoom().getId(),
                chat.getUser().getId(),
                chat.getUser().getNickName(),
                chat.getType(),
                chat.getContent(),
                chat.getCreatedAt(),
                chat.getUser().getId().equals(userId)
        );
    }

    private ChatMessageSendResponse toChatMessageSendResponse(Chat chat, User user) {
        return new ChatMessageSendResponse(
                chat.getId(),
                chat.getChatRoom().getId(),
                user.getId(),
                user.getNickName(),
                chat.getType(),
                chat.getContent(),
                chat.getCreatedAt()
        );
    }

    private ChatRoom getChatRoom(Long chatRoomId) {
        return chatRoomRepository.findById(chatRoomId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.NOT_FOUND_CHAT_ROOM));
    }

    private ChatRoomUser getChatRoomUser(Long chatRoomId, Long userId) {
        return chatRoomUserRepository.findByChatRoomIdAndUserId(chatRoomId, userId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.FORBIDDEN_CHAT_ROOM));
    }

    private void validateParticipant(Long chatRoomId, Long userId) {
        chatRoomUserRepository.findByChatRoomIdAndUserId(chatRoomId, userId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.FORBIDDEN_CHAT_ROOM));
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(GeneralErrorCode.NOT_FOUND));
    }
}