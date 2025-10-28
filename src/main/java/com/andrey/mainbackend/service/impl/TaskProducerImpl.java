package com.andrey.mainbackend.service.impl;

import com.andrey.mainbackend.dto.CheckRq;
import com.andrey.mainbackend.enums.TaskStatus;
import com.andrey.mainbackend.model.Task;
import com.andrey.mainbackend.service.RedisService;
import com.andrey.mainbackend.service.TaskProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskProducerImpl implements TaskProducer {
    private final RedisService redisService;

    @Override
    public UUID save(CheckRq checkRq) {

        Task task = Task.builder()
                .id(UUID.randomUUID())
                .url(normalizeUrl(checkRq.url()))
                .checkType(checkRq.checkType())
                .status(TaskStatus.QUEUED)
                .createdAt(Instant.now())
                .build();

        redisService.save(task);
        return task.getId();
    }

    private String normalizeUrl(String url) {
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return "https://" + url;
        }
        return url;
    }
}
