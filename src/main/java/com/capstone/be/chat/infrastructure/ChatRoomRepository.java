package com.capstone.be.chat.infrastructure;

import com.capstone.be.chat.domain.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {

    @Query("""
            select cr
            from ChatRoom cr
            join ChatRoomUser cru1 on cru1.chatRoom = cr
            join ChatRoomUser cru2 on cru2.chatRoom = cr
            where cr.type = com.capstone.be.chat.enums.ChatRoomType.DM
              and cru1.user.id = :userId
              and cru2.user.id = :otherUserId
            """)
    Optional<ChatRoom> findDirectMessageRoom(Long userId, Long otherUserId);
}
