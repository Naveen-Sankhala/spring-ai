package com.eazybytes.dockermodel.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
public class ChatController {

	private final ChatClient chatClient;

	ChatController(ChatClient.Builder chatClientBuilder){
		this.chatClient = chatClientBuilder.build();
	}

	@GetMapping("/chat")
	public ResponseEntity<?> chat(@RequestParam("message") String message){
		return ResponseEntity.status(HttpStatus.OK).body(chatClient.prompt(message).call().content());
	}

}
