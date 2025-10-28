package com.andrey.mainbackend.dto.user;

import java.util.UUID;

public record UserRs(
        UUID id,
        String username
) {
}
