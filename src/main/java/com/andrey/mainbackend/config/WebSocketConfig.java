package com.andrey.mainbackend.config;

import com.andrey.mainbackend.websocket.TaskResultWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {
    private final TaskResultWebSocketHandler taskResultHandler;

    public WebSocketConfig(TaskResultWebSocketHandler taskResultHandler) {
        this.taskResultHandler = taskResultHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(taskResultHandler, "/api/ws/task/{taskId}")
                .setAllowedOriginPatterns(
                        "https://*.ngrok-free.app",
                        "https://*.trycloudflare.com"
                );
//                .addInterceptors(new WsInterceptor(jwtService))
    }
}
