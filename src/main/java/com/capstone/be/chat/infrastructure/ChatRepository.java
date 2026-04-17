package com.capstone.be.chat.infrastructure;

import com.capstone.be.chat.domain.Chat;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatRepository extends JpaRepository<Chat, Long> {

    Optional<Chat> findTopByChatRoomIdOrderByIdDesc(Long chatRoomId);

    long countByChatRoomIdAndIdGreaterThanAndUserIdNot(Long chatRoomId, Long messageId, Long userId);

    List<Chat> findByChatRoomIdOrderByIdDesc(Long chatRoomId, Pageable pageable);

    List<Chat> findByChatRoomIdAndIdLessThanOrderByIdDesc(Long chatRoomId, Long messageId, Pageable pageable);
}
