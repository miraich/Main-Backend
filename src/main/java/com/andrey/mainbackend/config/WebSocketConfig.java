package com.andrey.mainbackend.config;

import com.andrey.mainbackend.service.JwtService;
import com.andrey.mainbackend.service.impl.TaskResultListenerImpl;
import com.andrey.mainbackend.websocket.TaskResultWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {
    private final TaskResultWebSocketHandler taskResultHandler;
    private final TaskResultListenerImpl listener;
    private final JwtService jwtService;

    public WebSocketConfig(TaskResultWebSocketHandler taskResultHandler,
                           TaskResultListenerImpl listener,
                           JwtService jwtService) {
        this.taskResultHandler = taskResultHandler;
        this.listener = listener;
        this.jwtService = jwtService;
        taskResultHandler.setListener(listener);
    }


    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(taskResultHandler, "/ws/task/{taskId}")
//                .addInterceptors(new WsInterceptor(jwtService))
                .setAllowedOrigins("*");
    }
}
