package com.mftplus.correspondence.dto;

import com.mftplus.correspondence.enums.RecipientType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class LetterRecipientDto {
    private UUID employeeId;
    private UUID departmentId;
    private String externalRecipient;
    private RecipientType type;
    private LocalDateTime readAt;
    private LocalDateTime deliveredAt;

//    #TODO Relationships

}
