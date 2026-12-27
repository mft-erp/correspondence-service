package com.mftplus.correspondence.dto.response;

import com.mftplus.correspondence.enums.RecipientType;

import java.time.Instant;
import java.util.UUID;

public record LetterRecipientResponse(
        UUID employeeId,
        UUID departmentId,
        String externalRecipient,
        RecipientType type,
        Instant readAt,
        Instant deliveredAt
        //    #TODO Relationships)
             )
{}
