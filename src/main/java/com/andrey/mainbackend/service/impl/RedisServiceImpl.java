package com.andrey.mainbackend.service.impl;

import com.andrey.mainbackend.model.Task;
import com.andrey.mainbackend.repository.RedisRepository;
import com.andrey.mainbackend.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.stereotype.Service;

import java.util.SequencedCollection;

@Service
@RequiredArgsConstructor
public class RedisServiceImpl implements RedisService {
    private final RedisRepository redisTemplate;

    @Override
    public void save(Task task) {
        redisTemplate.save(task);
    }

    @Override
    public SequencedCollection<MapRecord<String, Object, Object>> read(String taskId) {
        return redisTemplate.read(taskId);
    }

    @Override
    public Long acknowledge(MapRecord<String, Object, Object> task, String taskId) {
        return redisTemplate.acknowledge(task, taskId);
    }
}
