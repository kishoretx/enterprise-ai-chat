package com.example.app.service;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;
import java.util.*;
import com.example.app.model.*;
@Service
public class LlmService{
 private final WebClient client;
 @Value("${llm.model}") String model;
 public LlmService(WebClient c){client=c;}
 public String chat(List<Msg> msgs){
  ChatRequest req=new ChatRequest(model,msgs);
  ChatResponse res=client.post().uri("/responses")
   .bodyValue(req).retrieve().bodyToMono(ChatResponse.class).block();
  return res.choices.get(0).message.content;
 }
}
