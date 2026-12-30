package com.example.mcpclient.controller;

import com.example.mcpclient.util.ToolUtil;
import io.modelcontextprotocol.client.McpSyncClient;
import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("api")
@AllArgsConstructor(onConstructor = @__(@Autowired))
public class ChatController {

    private final ChatClient chatClient;
    private final List<McpSyncClient> mcpClients;

    @GetMapping("/chat")
    public ResponseEntity<String> helpDesk(@RequestHeader("userId") String userId,
                                           @RequestParam("message") String message) {
        /**
         * Tool Filter : Why ? Decrease token usage - By default, MCP Client will send all the tools available to LLM increasing token usage consumption
         * Hence we're trying to filter out tools per usecase, thereby decreasing token consumption.
         * 1. Use ToolUtil to filter out the tool(s) from a particular MCP server
         * 2. Associate only those tools to the chat client.
         * 3. Remember to remove the default tool callbacks while initializing chat client.
         * */
        //ToolCallback[] tools = ToolUtil.selectToolsFor(mcpClients, "helpdesk-mcp-server", null);
        String answer = chatClient.prompt()
                .system(s -> s.text("""
                                The current user's userId is {userId}.
                                Always use this userId when calling tools that need a userId.
                                Never ask the user for their userId.
                                """)
                        .param("userId", userId))
                .advisors(a -> a.param(CONVERSATION_ID, userId))
                .user(message)
                //.tools(tools)
                .call().content();
        return ResponseEntity.ok(answer);
    }
}
