package com.andrey.mainbackend.websocket;

import com.andrey.mainbackend.service.impl.TaskResultListenerImpl;
import org.springframework.context.annotation.Lazy;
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
public class TaskResultWebSocketHandler extends TextWebSocketHandler {
    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    private final TaskResultListenerImpl listener;

    public TaskResultWebSocketHandler(@Lazy TaskResultListenerImpl listener) {
        this.listener = listener;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String taskId = getTaskId(session);
        sessions.put(taskId, session);
        listener.registerListener(taskId);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        String taskId = getTaskId(session);
        sessions.remove(taskId);
        listener.unregisterListener(taskId);
    }

    private String getTaskId(WebSocketSession session) {
        String uri = Objects.requireNonNull(session.getUri()).toString();
        return uri.substring(uri.lastIndexOf('/') + 1);
    }

    public void sendResultToClient(String taskIdClient, String data) {
        WebSocketSession session = sessions.get(taskIdClient);
        if (session != null && session.isOpen()) {
            try {
                session.sendMessage(new TextMessage(data));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
