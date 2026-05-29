package com.example.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

import java.time.LocalDateTime;

@Entity
public class ChatMessage {

 @Id
 @GeneratedValue
 private Long id;

 private String sessionId;

 private String role;

 @Lob
 private String content;   // ✅ No size limit

 private LocalDateTime createdAt = LocalDateTime.now();

 public ChatMessage() {}

 public ChatMessage(String s, String r, String c) {
  sessionId = s;
  role = r;
  content = c;
 }

 public String getRole() { return role; }
 public String getContent() { return content; }
}