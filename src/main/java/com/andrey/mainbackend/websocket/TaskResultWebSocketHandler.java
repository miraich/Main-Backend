package com.andrey.mainbackend.websocket;

import com.andrey.mainbackend.service.impl.TaskResultListenerImpl;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Component
@RequiredArgsConstructor
public class TaskResultWebSocketHandler extends TextWebSocketHandler {
    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    @Setter
    private TaskResultListenerImpl listener;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String taskId = getTaskId(session);
        sessions.put(taskId, session);
        if (listener != null) {
            listener.startListening(taskId);
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        String taskId = getTaskId(session);
        sessions.remove(taskId);
    }

    private String getTaskId(WebSocketSession session) {
        String uri = Objects.requireNonNull(session.getUri()).toString();
        return uri.substring(uri.lastIndexOf('/') + 1);
    }

    public void sendResultToClient(String taskId, String resultJson) {
        WebSocketSession session = sessions.get(taskId);
        if (session != null && session.isOpen()) {
            try {
                session.sendMessage(new TextMessage(resultJson));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public boolean isClientConnected(String taskId) {
        WebSocketSession session = sessions.get(taskId);
        return session != null && session.isOpen();
    }


}
