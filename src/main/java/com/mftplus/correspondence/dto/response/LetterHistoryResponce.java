package com.mftplus.correspondence.dto.response;

import com.mftplus.correspondence.enums.LetterAction;

import java.time.Instant;
import java.util.UUID;

public record LetterHistoryResponce(
        UUID actorUserId,
        LetterAction action,
        String description,
        Instant occurredAt
       //    TODO Relationships
) {
}
