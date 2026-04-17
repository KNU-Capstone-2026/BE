package com.capstone.be.chat.infrastructure;

import com.capstone.be.chat.domain.ChatRoomUser;
import com.capstone.be.chat.domain.enums.ChatRoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatRoomUserRepository extends JpaRepository<ChatRoomUser, Long> {

    List<ChatRoomUser> findAllByUserId(Long userId);

    List<ChatRoomUser> findAllByChatRoomId(Long chatRoomId);

    Optional<ChatRoomUser> findByChatRoomIdAndUserId(Long chatRoomId, Long userId);

    List<ChatRoomUser> findAllByChatRoomTypeAndUserIdIn(ChatRoomType type, List<Long> userIds);
}
