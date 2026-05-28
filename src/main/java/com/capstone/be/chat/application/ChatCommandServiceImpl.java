package com.capstone.be.chat.application;

import com.capstone.be.chat.presentation.dto.req.ChatMessageReadRequest;
import com.capstone.be.chat.presentation.dto.req.ChatMessageSendRequest;
import com.capstone.be.chat.presentation.dto.req.ChatRoomCreateRequest;
import com.capstone.be.chat.presentation.dto.res.ChatMessageReadResponse;
import com.capstone.be.chat.presentation.dto.res.ChatMessageSendResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomCreateResponse;
import com.capstone.be.chat.presentation.dto.res.ChatRoomParticipantResponse;
import com.capstone.be.chat.domain.Chat;
import com.capstone.be.chat.domain.ChatRoom;
import com.capstone.be.chat.domain.ChatRoomUser;
import com.capstone.be.chat.domain.enums.ChatRoomType;
import com.capstone.be.chat.domain.enums.ChatType;
import com.capstone.be.global.api.error.domain.ChatErrorCode;
import com.capstone.be.chat.infrastructure.ChatRepository;
import com.capstone.be.chat.infrastructure.ChatRoomRepository;
import com.capstone.be.chat.infrastructure.ChatRoomUserRepository;
import com.capstone.be.global.api.exception.BusinessException;
import com.capstone.be.user.domain.User;
import com.capstone.be.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class ChatCommandServiceImpl implements ChatCommandService {

    private final ChatRoomRepository chatRoomRepository;
    private final ChatRoomUserRepository chatRoomUserRepository;
    private final ChatRepository chatRepository;
    private final UserRepository userRepository;

    @Override
    public ChatRoomCreateResponse createChatRoom(ChatRoomCreateRequest request, Long userId) {

        validateCreateRoomRequest(request);

        User me = getUser(userId);

        Set<Long> participantIds = new LinkedHashSet<>(request.userIds() == null ? List.of() : request.userIds());
        participantIds.add(userId);

        if (request.type() == ChatRoomType.DM) {
            if (participantIds.size() != 2) {
                throw new BusinessException(ChatErrorCode.INVALID_CHAT_ROOM_REQUEST);
            }

            List<Long> ids = new ArrayList<>(participantIds);
            Long otherUserId = ids.get(0).equals(userId) ? ids.get(1) : ids.get(0);

            User otherUser = getUser(otherUserId);

            ChatRoom existingRoom = chatRoomRepository.findDirectMessageRoom(ChatRoomType.DM, userId, otherUserId).orElse(null);
            if (existingRoom != null) {
                return new ChatRoomCreateResponse(
                        existingRoom.getId(),
                        existingRoom.getType(),
                        existingRoom.getRoomName(),
                        getParticipants(existingRoom),
                        existingRoom.getCreatedAt()
                );
            }

            ChatRoom chatRoom = chatRoomRepository.save(
                    ChatRoom.builder()
                            .type(ChatRoomType.DM)
                            .roomName(request.roomName())
                            .build()
            );

            chatRoomUserRepository.save(
                    ChatRoomUser.builder()
                            .user(me)
                            .chatRoom(chatRoom)
                            .lastReadMessageId(null)
                            .build()
            );

            chatRoomUserRepository.save(
                    ChatRoomUser.builder()
                            .user(otherUser)
                            .chatRoom(chatRoom)
                            .lastReadMessageId(null)
                            .build()
            );

            return new ChatRoomCreateResponse(
                    chatRoom.getId(),
                    chatRoom.getType(),
                    chatRoom.getRoomName(),
                    getParticipants(chatRoom),
                    chatRoom.getCreatedAt()
            );
        }

        if (participantIds.size() < 2) {
            throw new BusinessException(ChatErrorCode.INVALID_CHAT_ROOM_REQUEST);
        }

        ChatRoom chatRoom = chatRoomRepository.save(
                ChatRoom.builder()
                        .type(request.type())
                        .roomName(request.roomName())
                        .build()
        );

        for (Long participantId : participantIds) {
            User participant = getUser(participantId);
            chatRoomUserRepository.save(
                    ChatRoomUser.builder()
                            .user(participant)
                            .chatRoom(chatRoom)
                            .lastReadMessageId(null)
                            .build()
            );
        }

        return new ChatRoomCreateResponse(
                chatRoom.getId(),
                chatRoom.getType(),
                chatRoom.getRoomName(),
                getParticipants(chatRoom),
                chatRoom.getCreatedAt()
        );
    }

    @Override
    public ChatMessageSendResponse sendMessage(ChatMessageSendRequest request, Long userId) {

        if (request == null || request.chatRoomId() == null || request.content() == null || request.content().isBlank()) {
            throw new BusinessException(ChatErrorCode.INVALID_CHAT_MESSAGE_REQUEST);
        }

        User sender = getUser(userId);
        ChatRoom chatRoom = getChatRoom(request.chatRoomId());
        validateParticipant(chatRoom.getId(), userId);

        ChatType chatType = request.type() == null ? ChatType.TEXT : request.type();

        Chat chat = chatRepository.save(
                Chat.builder()
                        .chatRoom(chatRoom)
                        .user(sender)
                        .type(chatType)
                        .content(request.content())
                        .build()
        );

        ChatRoomUser senderRoomUser = getChatRoomUser(chatRoom.getId(), userId);
        senderRoomUser.updateLastReadMessageId(chat.getId());

        return new ChatMessageSendResponse(
                chat.getId(),
                chatRoom.getId(),
                sender.getId(),
                sender.getNickName(),
                chat.getType(),
                chat.getContent(),
                chat.getCreatedAt()
        );
    }

    @Override
    public ChatMessageReadResponse readMessage(ChatMessageReadRequest request, Long userId) {

        if (request == null || request.chatRoomId() == null || request.lastReadMessageId() == null) {
            throw new BusinessException(ChatErrorCode.INVALID_CHAT_READ_REQUEST);
        }

        ChatRoom chatRoom = getChatRoom(request.chatRoomId());
        validateParticipant(chatRoom.getId(), userId);

        ChatRoomUser chatRoomUser = getChatRoomUser(chatRoom.getId(), userId);

        boolean exists = chatRepository.existsByIdAndChatRoomId(request.lastReadMessageId(), chatRoom.getId());
        if (!exists) {
            throw new BusinessException(ChatErrorCode.NOT_FOUND_CHAT_MESSAGE);
        }

        Long currentLastReadMessageId = chatRoomUser.getLastReadMessageId();
        if (currentLastReadMessageId == null || currentLastReadMessageId < request.lastReadMessageId()) {
            chatRoomUser.updateLastReadMessageId(request.lastReadMessageId());
        }

        return new ChatMessageReadResponse(
                chatRoom.getId(),
                userId,
                chatRoomUser.getLastReadMessageId(),
                LocalDateTime.now()
        );
    }

    private void validateCreateRoomRequest(ChatRoomCreateRequest request) {
        if (request == null || request.type() == null) {
            throw new BusinessException(ChatErrorCode.INVALID_CHAT_ROOM_REQUEST);
        }
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.NOT_FOUND_CHAT_USER));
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

    private ChatRoomUser getChatRoomUser(Long chatRoomId, Long userId) {
        return chatRoomUserRepository.findByChatRoomIdAndUserId(chatRoomId, userId)
                .orElseThrow(() -> new BusinessException(ChatErrorCode.NOT_FOUND_CHAT_ROOM_USER));
    }

    private List<ChatRoomParticipantResponse> getParticipants(ChatRoom chatRoom) {
        return chatRoomUserRepository.findAllByChatRoomId(chatRoom.getId()).stream()
                .map(chatRoomUser -> new ChatRoomParticipantResponse(
                        chatRoomUser.getUser().getId(),
                        chatRoomUser.getUser().getNickName()
                ))
                .toList();
    }
}
