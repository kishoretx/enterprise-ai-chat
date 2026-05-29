package com.example.app.model;
import java.util.*;
public class ChatResponse{
 public List<Choice> choices;
 public static class Choice{public Message message;}
 public static class Message{public String content;}
}
