package com.andrey.mainbackend.service;

import com.andrey.mainbackend.model.Task;

public interface RabbitService {
    void save(Task task);
}
