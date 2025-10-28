package com.andrey.mainbackend.dto;

import com.andrey.mainbackend.enums.CheckType;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder(toBuilder = true)
public record CheckRq(
        @NotBlank
//        @URL
        String url,

        @NotBlank
        CheckType checkType
) {
}
