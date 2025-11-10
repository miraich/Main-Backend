package com.andrey.mainbackend.service.impl;

import com.andrey.mainbackend.config.RabbitConfig;
import com.andrey.mainbackend.websocket.TaskResultWebSocketHandler;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TaskResultListenerImpl {
    private final TaskResultWebSocketHandler handler;
    private final ConnectionFactory connectionFactory;
    private final RabbitAdmin rabbitAdmin;
    private final DirectExchange resultExchange;
    private final Map<String, SimpleMessageListenerContainer> taskListeners = new ConcurrentHashMap<>();

    public TaskResultListenerImpl(ConnectionFactory connectionFactory, @Lazy TaskResultWebSocketHandler handler,
                                  RabbitAdmin rabbitAdmin, DirectExchange resultExchange) {
        this.connectionFactory = connectionFactory;
        this.handler = handler;
        this.rabbitAdmin = rabbitAdmin;
        this.resultExchange = resultExchange;
    }

    public void registerListener(String taskId) {
        if (taskListeners.containsKey(taskId)) {
            return;
        }

        String queueName = RabbitConfig.RESULT_ROUTING_KEY + taskId;

        SimpleMessageListenerContainer container = new SimpleMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.setQueueNames(queueName);

        container.setMessageListener(message -> {
            try {
                handler.sendResultToClient(taskId, new String(message.getBody()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        container.start();

        taskListeners.put(taskId, container);
        System.out.println("Started listening for task: " + taskId);
    }

    public void unregisterListener(String taskId) {
        SimpleMessageListenerContainer container = taskListeners.remove(taskId);
        if (container != null) {
            container.stop();
        }
    }

    public void createResultQueue(String taskId) {
        String queueName = RabbitConfig.RESULT_ROUTING_KEY + taskId;

        Map<String, Object> args = new HashMap<>();
        Queue queue = new Queue(queueName, true, false, true, args);
        rabbitAdmin.declareQueue(queue);

        Binding binding = BindingBuilder.bind(queue)
                .to(resultExchange)
                .with(queueName);
        rabbitAdmin.declareBinding(binding);
    }
}
