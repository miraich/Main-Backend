package com.andrey.mainbackend.dto.auth;

import com.andrey.mainbackend.dto.user.UserRs;
import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder(toBuilder = true)
public record SignInRs(
        UserRs user,

        String accessToken
) {
}
