package com.andrey.mainbackend.repository;

import com.andrey.mainbackend.config.RabbitConfig;
import com.andrey.mainbackend.model.Task;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Repository;

import static com.andrey.mainbackend.config.RabbitConfig.TASK_ROUTING_KEY;

@Repository
@RequiredArgsConstructor
public class RabbitRepository {
    private final RabbitTemplate rabbitTemplate;

    public void save(Task task) {
        try {
            rabbitTemplate.convertAndSend(
                    RabbitConfig.TASK_EXCHANGE,
                    TASK_ROUTING_KEY + task.getCheckType(),
                    task
            );
            System.out.println("Task published: " + task.getId());
        } catch (AmqpException e) {
            e.printStackTrace();
        }
    }
}
