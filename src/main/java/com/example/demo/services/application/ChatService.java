package com.example.demo.services.application;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ChatRequest;


@Service
public class ChatService {
	private final ChatClient chatClient;

	public ChatService(ChatClient.Builder builder) {
		chatClient = builder.build();
	}

	public String chat(ChatRequest request) {
		return chatClient.prompt(request.message())
				.call()
				.content();

	}

}
