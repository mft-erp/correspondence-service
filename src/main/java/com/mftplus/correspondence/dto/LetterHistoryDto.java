package com.mftplus.correspondence.dto;

import com.mftplus.correspondence.enums.LetterAction;
import java.time.LocalDateTime;
import java.util.UUID;

public record LetterHistoryDto (
     UUID actorUserId,
     LetterAction action,
     String description,
     LocalDateTime occurredAt
)
//    TODO Relationships
{}
