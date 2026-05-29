package com.example.app.config;
import org.springframework.context.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;
@Configuration
public class WebClientConfig{
 @Value("${llm.base-url}") String url;
 @Value("${llm.api-key}") String key;
 @Bean
 public WebClient webClient(){
  return WebClient.builder().baseUrl(url)
   .defaultHeader("Content-Type","application/json")
   .defaultHeader("api-key",key).build();
 }}