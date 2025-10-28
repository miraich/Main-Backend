package com.andrey.mainbackend.model;

import com.andrey.mainbackend.enums.CheckType;
import com.andrey.mainbackend.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Task {
    private UUID id;
    private TaskStatus status;
    private CheckType checkType;
    private String url;
    private Instant createdAt;
}
