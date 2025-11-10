package com.andrey.mainbackend.dto;

import com.andrey.mainbackend.enums.TaskStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public abstract class AbstractCheckResult {
    protected UUID id;
    protected TaskStatus status;
    protected Agent agent;
    protected String resolvedIp;
    protected String error;
}
