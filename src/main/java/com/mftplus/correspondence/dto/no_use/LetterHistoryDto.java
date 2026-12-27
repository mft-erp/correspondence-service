package com.mftplus.correspondence.dto.no_use;

import com.mftplus.correspondence.enums.LetterAction;

import java.time.Instant;
import java.util.UUID;

public record LetterHistoryDto (
     UUID actorUserId,
     LetterAction action,
     String description,
     Instant occurredAt
)
//    TODO Relationships
{}
