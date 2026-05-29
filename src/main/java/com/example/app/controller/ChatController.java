package com.example.app.controller;
import org.springframework.web.bind.annotation.*;
import com.example.app.service.ChatService;
@RestController
@RequestMapping("/api/chat")
public class ChatController{
 private final ChatService svc;
 public ChatController(ChatService s){svc=s;}
 @PostMapping
 public String chat(@RequestParam String sessionId,@RequestBody String body){
  return svc.chat(sessionId,body);
 }
}
