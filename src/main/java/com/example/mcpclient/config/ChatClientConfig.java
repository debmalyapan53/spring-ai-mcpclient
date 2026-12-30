package com.example.mcpclient.config;

import io.modelcontextprotocol.client.McpClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.mcp.customizer.McpClientCustomizer;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Slf4j
@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient geminiChatClient(GoogleGenAiChatModel chatModel,
                                       MessageChatMemoryAdvisor memoryAdvisor,
                                       SimpleLoggerAdvisor geminiLoggerAdvisor,
                                       ToolCallbackProvider toolCallbackProvider) {
        return ChatClient.builder(chatModel)
                .defaultAdvisors(List.of(geminiLoggerAdvisor, memoryAdvisor))
                .defaultTools(toolCallbackProvider)
                .build();
    }

    /// register a listener to detect these tool changes
    @Bean
    public McpClientCustomizer<McpClient.SyncSpec> mcpSyncClientCustomizer() {
        return (name, mcpClientSpec) -> {
            mcpClientSpec.toolsChangeConsumer(tools -> {
                log.info("Detected tools changes.");
            });
        };
    }

}
