package com.capstone.be.chat.infrastructure;

import com.capstone.be.chat.domain.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChatRepository extends JpaRepository<Chat, Long> {

    Optional<Chat> findTopByChatRoomIdOrderByIdDesc(Long chatRoomId);

    List<Chat> findTop50ByChatRoomIdOrderByIdDesc(Long chatRoomId);

    List<Chat> findTop50ByChatRoomIdAndIdLessThanOrderByIdDesc(Long chatRoomId, Long id);

    boolean existsByChatRoomIdAndIdLessThan(Long chatRoomId, Long id);

    boolean existsByIdAndChatRoomId(Long id, Long chatRoomId);

    Long countByChatRoomIdAndUserIdNot(Long chatRoomId, Long userId);

    Long countByChatRoomIdAndIdGreaterThanAndUserIdNot(Long chatRoomId, Long id, Long userId);
}
