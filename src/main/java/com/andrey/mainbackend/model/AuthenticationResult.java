package com.andrey.mainbackend.model;

import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder(toBuilder = true)
public record AuthenticationResult(
        UserPrincipal userPrincipal, String accessToken
) {
}
