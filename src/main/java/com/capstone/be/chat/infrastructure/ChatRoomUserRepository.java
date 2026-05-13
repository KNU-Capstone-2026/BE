package com.capstone.be.chat.infrastructure;

import com.capstone.be.chat.domain.ChatRoomUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChatRoomUserRepository extends JpaRepository<ChatRoomUser, Long> {

    boolean existsByChatRoomIdAndUserId(Long chatRoomId, Long userId);

    Optional<ChatRoomUser> findByChatRoomIdAndUserId(Long chatRoomId, Long userId);

    List<ChatRoomUser> findAllByChatRoomId(Long chatRoomId);

    List<ChatRoomUser> findAllByUserId(Long userId);
}
