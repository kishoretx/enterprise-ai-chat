package com.example.app.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import com.example.app.entity.ChatMessage;
public interface ChatRepo extends JpaRepository<ChatMessage,Long>{
 List<ChatMessage> findBySessionId(String sessionId);
}
