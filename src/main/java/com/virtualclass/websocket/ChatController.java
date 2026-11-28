package com.virtualclass.websocket;

import com.virtualclass.entity.*;
import com.virtualclass.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller @RequiredArgsConstructor
public class ChatController {
    private final ChatMessageRepository messages;
    private final ClassroomRepository classrooms;
    private final UserRepository users;
    private final SimpMessagingTemplate broker;

    @MessageMapping("/chat/{classroomId}")
    public void send(@DestinationVariable Long classroomId, ChatPayload payload) {
        Classroom classroom=classrooms.findById(classroomId).orElseThrow();
        User user=users.findByEmail(payload.senderEmail()).orElseThrow();
        ChatMessage message=new ChatMessage(); message.setClassroom(classroom); message.setUser(user); message.setMessage(payload.message());
        messages.save(message);
        ChatPayload response=new ChatPayload(user.getName(),user.getEmail(),payload.message(),message.getSentAt().toString());
        broker.convertAndSend("/topic/classroom/"+classroomId+"/chat",response);
    }
    public record ChatPayload(String senderName,String senderEmail,String message,String sentAt){}
}
