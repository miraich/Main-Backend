package com.andrey.mainbackend.service;

import com.andrey.mainbackend.dto.check.CheckRq;

import java.util.UUID;

public interface TaskProducer {
    UUID save(CheckRq checkRq);
}
