package com.andrey.mainbackend.service.impl;

import com.andrey.mainbackend.service.RedisService;
import com.andrey.mainbackend.websocket.TaskResultWebSocketHandler;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.RedisSystemException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskResultListenerImpl {
    private final RedisService redisService;
    private final TaskResultWebSocketHandler wsHandler;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private final Map<String, Thread> activeListeners = new ConcurrentHashMap<>();


    public void startListening(String taskId) {
        activeListeners.computeIfAbsent(taskId, id -> {
            Thread listenerThread = new Thread(() -> listenTask(id));
            listenerThread.start();
            return listenerThread;
        });
    }

    private void listenTask(String taskId) {
        while (wsHandler.isClientConnected(taskId)) {
            try {
                var messages = redisService.read(taskId);
                if (messages == null || messages.isEmpty()) {
                    continue;
                }

                for (var msg : messages) {
                    Map<Object, Object> raw = msg.getValue();
                    Map<String, String> data = raw.entrySet().stream()
                            .collect(Collectors.toMap(
                                    e -> e.getKey().toString(),
                                    e -> e.getValue() == null ? "" : e.getValue().toString()
                            ));
                    String resultJson = objectMapper.writeValueAsString(data);
                    wsHandler.sendResultToClient(taskId, resultJson);
                    redisService.acknowledge(msg, taskId);
                }
                activeListeners.remove(taskId);
            } catch (JsonProcessingException |RedisSystemException e) {
                e.printStackTrace();
            }
        }
    }
}
