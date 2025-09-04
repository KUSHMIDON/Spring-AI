package com.example.SpringAI.controller;

import com.example.SpringAI.service.AiService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AiController {

  private final AiService aiService;

  public AiController(AiService aiService) {
    this.aiService = aiService;
  }

  @GetMapping("/")
  @ResponseBody
  public String ask1() {
    return "Hello World!";
  }

  @GetMapping("/ask")
  @ResponseBody
  public String ask(@RequestParam String question) {
    return aiService.askAi(question);
  }


}

