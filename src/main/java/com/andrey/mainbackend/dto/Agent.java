package com.andrey.mainbackend.dto;

import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder(toBuilder = true)
public record Agent(
        String id,
        Location location
) {
}
