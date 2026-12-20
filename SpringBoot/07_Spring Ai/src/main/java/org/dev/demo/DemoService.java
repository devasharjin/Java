package org.dev.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
     final ChatClient chatClient;
    DemoService(ChatClient chatClient){
        this.chatClient = chatClient;
    }
    public String getResponse(String msg){
        return chatClient
                .prompt()
                .user(msg)
                .call()
                .content();
    }
}
