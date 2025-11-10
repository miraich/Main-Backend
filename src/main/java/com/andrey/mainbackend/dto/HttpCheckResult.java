package com.andrey.mainbackend.dto;

import com.andrey.mainbackend.enums.TaskStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class HttpCheckResult extends AbstractCheckResult {
    private Integer statusCode;
    private Map<String, String> headers;
    private Long responseTimeMillis;

    public HttpCheckResult(UUID id, Integer statusCode, Map<String, String> headers, Long responseTimeMillis, TaskStatus status,
                           Agent agent, String resolvedIp, String error) {
        this.statusCode = statusCode;
        this.headers = headers;
        this.responseTimeMillis = responseTimeMillis;
        super.id = id;
        super.agent = agent;
        super.status = status;
        super.resolvedIp = resolvedIp;
        super.error = error;
    }
}
