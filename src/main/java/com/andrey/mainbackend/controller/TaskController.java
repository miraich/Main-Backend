package com.andrey.mainbackend.controller;

import com.andrey.mainbackend.dto.CheckRq;
import com.andrey.mainbackend.service.TaskProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/check")
public class TaskController {
    private final TaskProducer taskProducer;

    @ResponseStatus(HttpStatus.ACCEPTED)
    @PostMapping("/http")
    public Map<String, UUID> check(@RequestBody CheckRq checkRq) {
        return Map.of("taskId", taskProducer.save(checkRq));
    }

    @GetMapping("/test")
    public String test() {
        return "test";
    }
}
