package com.andrey.mainbackend.repository;

import com.andrey.mainbackend.model.Task;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.connection.stream.StreamOffset;
import org.springframework.data.redis.connection.stream.StreamReadOptions;
import org.springframework.data.redis.connection.stream.StreamRecords;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.Map;
import java.util.SequencedCollection;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class RedisRepository {
    private final RedisTemplate<String, String> redisTemplate;

    private static final String TASK_STREAM = "check-tasks";
    private static final String RESULT_STREAM = "check-results";

    private static final String BACKEND_GROUP = "backend-group";
    public static final String MAIN_BACKEND_ID = UUID.randomUUID().toString();

    @PostConstruct
    public void init() {
        try {
            redisTemplate.opsForStream()
                    .createGroup(RESULT_STREAM, BACKEND_GROUP);
            System.out.println("Created consumer group 'backend-group'");
        } catch (Exception e) {
            System.out.println("Group 'backend-group' already exists or stream not found: " + e.getMessage());
        }
    }

    public void save(Task task) {
        Map<String, String> map = Map.of(
                "taskId", task.getId().toString(),
                "url", task.getUrl(),
                "checkType", task.getCheckType().toString(),
                "status", task.getStatus().toString(),
                "createdAt", task.getCreatedAt().toString()
        );
        System.out.println("save task: " + task.getId());
        redisTemplate.opsForStream().add(StreamRecords.mapBacked(map).withStreamKey(TASK_STREAM));
    }

    public SequencedCollection<MapRecord<String, Object, Object>> read(String taskId) {
        return redisTemplate.opsForStream().read(
                Consumer.from(BACKEND_GROUP, MAIN_BACKEND_ID),
                StreamReadOptions.empty().block(Duration.ofSeconds(1)).count(20),
                StreamOffset.create(RESULT_STREAM + ":" + taskId, ReadOffset.lastConsumed())
        );
    }

    public Long acknowledge(MapRecord<String, Object, Object> task, String taskId) {
        return redisTemplate.opsForStream().acknowledge(RESULT_STREAM + ":" + taskId, BACKEND_GROUP, task.getId());
    }
}
