package com.mftplus.correspondence.dto.no_use;

import com.mftplus.correspondence.enums.RecipientType;

import java.time.LocalDateTime;
import java.util.UUID;

public record LetterRecipientDto (
     UUID employeeId,
     UUID departmentId,
     String externalRecipient,
     RecipientType type,
     LocalDateTime readAt,
     LocalDateTime deliveredAt
)
//    #TODO Relationships

{}
