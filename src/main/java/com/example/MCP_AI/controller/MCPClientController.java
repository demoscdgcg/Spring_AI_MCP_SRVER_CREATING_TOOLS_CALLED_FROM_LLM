package com.example.MCP_AI.controller;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class MCPClientController {
        private final ChatClient chatClient;

        public MCPClientController(ChatClient.Builder chatCliBuilder, ToolCallbackProvider toolCallbackProvider){
            this.chatClient = chatCliBuilder
                    .defaultToolCallbacks(toolCallbackProvider)
                    .build();
        }

        @GetMapping("/chat")
        public String chat(@RequestParam("message") String message){
            return chatClient
                    .prompt()
                    .user(message)
                    .call()
                    .content();
        }
}
