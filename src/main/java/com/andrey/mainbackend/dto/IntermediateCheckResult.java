package com.andrey.mainbackend.dto;

import com.andrey.mainbackend.enums.TaskStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class IntermediateCheckResult extends AbstractCheckResult {
    public IntermediateCheckResult(UUID id, TaskStatus status, Agent agent, String resolvedIp, String error) {
        super.id = id;
        super.status = status;
        super.agent = agent;
        super.resolvedIp = resolvedIp;
        super.error = error;
    }
}
