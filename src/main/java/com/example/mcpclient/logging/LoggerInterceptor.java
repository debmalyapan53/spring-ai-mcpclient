package com.example.mcpclient.logging;

import io.modelcontextprotocol.spec.McpSchema;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.mcp.annotation.McpLogging;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LoggerInterceptor {
    @McpLogging(clients = "demo") //clients are defined in application.properties
    public void onServerLog(McpSchema.LoggingLevel level,
                            String source,
                            String message) {
        log.debug("Received log from server - Level: {}, Source: {}, Message: {}", level, source, message);
    }
}
