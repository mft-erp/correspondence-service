package com.mftplus.correspondence.dto.request;

import com.mftplus.correspondence.enums.RecipientType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public record LetterRecipientRequest(

        UUID employeeId,

        UUID departmentId,

        String externalRecipient,

        @Enumerated(EnumType.STRING)
        @NotNull
        RecipientType type,

        Instant readAt,

        Instant deliveredAt,

        @NotNull
        UUID letterId
) {
}
