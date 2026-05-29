package com.example.app.model;
import java.util.*;
public class ChatRequest{public String model; public List<Msg> messages; public ChatRequest(){} public ChatRequest(String m,List<Msg> msgs){model=m;messages=msgs;}}