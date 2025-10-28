package com.andrey.mainbackend.service;

import com.andrey.mainbackend.dto.CheckRq;

import java.util.UUID;

public interface TaskProducer {
    UUID save(CheckRq checkRq);
}
