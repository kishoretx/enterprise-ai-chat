package com.example.app.service;
import org.springframework.stereotype.Service;
import java.util.*;
import com.example.app.repo.ChatRepo;
import com.example.app.entity.ChatMessage;
import com.example.app.model.Msg;
@Service
public class ChatService{
 private final ChatRepo repo; private final LlmService llm;
 public ChatService(ChatRepo r,LlmService l){repo=r;llm=l;}
 public String chat(String sessionId,String input){
  repo.save(new ChatMessage(sessionId,"user",input));
  List<ChatMessage> history=repo.findBySessionId(sessionId);
  List<Msg> msgs=new ArrayList<>();
  for(ChatMessage m:history){msgs.add(new Msg(m.getRole(),m.getContent()));}
  String res=llm.chat(msgs);
  repo.save(new ChatMessage(sessionId,"assistant",res));
  return res;
 }
}
