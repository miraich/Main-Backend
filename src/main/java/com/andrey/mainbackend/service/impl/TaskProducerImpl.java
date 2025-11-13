package com.andrey.mainbackend.service.impl;

import com.andrey.mainbackend.dto.check.CheckRq;
import com.andrey.mainbackend.enums.TaskStatus;
import com.andrey.mainbackend.listener.TaskResultListenerImpl;
import com.andrey.mainbackend.model.Task;
import com.andrey.mainbackend.service.RabbitService;
import com.andrey.mainbackend.service.TaskProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskProducerImpl implements TaskProducer {
    private final RabbitService rabbitService;
    private final TaskResultListenerImpl taskResultListener;

    @Override
    public UUID save(CheckRq checkRq) {

        Task task = Task.builder()
                .id(UUID.randomUUID())
                .url(checkRq.url())
                .checkType(checkRq.checkType())
                .status(TaskStatus.QUEUED)
                .createdAt(Instant.now())
                .build();

        taskResultListener.createResultQueue(task.getId().toString());
        rabbitService.save(task);
        return task.getId();
    }
}
