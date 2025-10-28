package com.andrey.mainbackend.service;

import com.andrey.mainbackend.model.Task;
import org.springframework.data.redis.connection.stream.MapRecord;

import java.util.SequencedCollection;

public interface RedisService {
    void save(Task task);

    SequencedCollection<MapRecord<String, Object, Object>> read(String taskId);

    Long acknowledge(MapRecord<String, Object, Object> task, String taskId);

}
