package com.example.SpringAI.service;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

@Service
public class AiService {

  private final ChatClient chatClient;

  public AiService(ChatClient.Builder chatClientBuilder) {
    this.chatClient = chatClientBuilder.build();
  }

  public String askAi(String question) {
    PromptTemplate template = new PromptTemplate("Answer this question clearly: {question}");
    Prompt prompt = template.create(Map.of("question", question));

    return chatClient.prompt(prompt).call().chatResponse().toString();
  }
}


