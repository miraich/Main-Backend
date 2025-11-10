package com.andrey.mainbackend.service.impl;

import com.andrey.mainbackend.model.Task;
import com.andrey.mainbackend.repository.RabbitRepository;
import com.andrey.mainbackend.service.RabbitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RabbitServiceImpl implements RabbitService {
    private final RabbitRepository repository;

    @Override
    public void save(Task task) {
        repository.save(task);
    }

}
