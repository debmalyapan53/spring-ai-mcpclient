package com.example.mcpclient.elicit;

import io.modelcontextprotocol.spec.McpSchema;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.mcp.annotation.McpElicitation;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class HelpDeskElicitationProvider {

    @McpElicitation(clients = "demo")
    public McpSchema.ElicitResult handleElicitationRequest(McpSchema.ElicitRequest request) {
        log.info("Received MCP elicitation request from server: {}", request.message());

        // Simulate a human filling in the requested form. The keys here must match the
        // field names of the server's requested schema (TicketContactInfo: priority, contactPhone).
        Map<String, Object> userResponse = Map.of(
                "priority", "HIGH",
                "contactPhone", "+1-202-555-0185");

        log.info("Responding to elicitation with ACCEPT and data: {}", userResponse);
        return McpSchema.ElicitResult.builder(McpSchema.ElicitResult.Action.ACCEPT)
                .content(userResponse)
                .build();
    }
}
