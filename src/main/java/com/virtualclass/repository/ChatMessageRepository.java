package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ChatMessageRepository extends JpaRepository<ChatMessage,Long> {
 List<ChatMessage> findTop100ByClassroomOrderBySentAtAsc(Classroom classroom);
}
