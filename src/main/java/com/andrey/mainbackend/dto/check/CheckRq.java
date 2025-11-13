package com.andrey.mainbackend.dto.check;

import com.andrey.mainbackend.enums.CheckType;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder(toBuilder = true)
public record CheckRq(
        @NotBlank
        String url,

        @NotBlank
        CheckType checkType
) {
}
