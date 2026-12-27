package com.mftplus.correspondence.dto.request;

import com.mftplus.correspondence.enums.LetterAction;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public record LetterHistoryRequest(
        @NotNull
        UUID actorUserId,

        @Enumerated(EnumType.STRING)
        @NotNull
        LetterAction action,

        @NotBlank
        String description,

        @NotBlank
        Instant occurredAt,

        @NotNull
        UUID letterId
) {
}
