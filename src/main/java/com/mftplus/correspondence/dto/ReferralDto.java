package com.mftplus.correspondence.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record ReferralDto (
     UUID fromEmployeeId,
     UUID toEmployeeId,
     UUID toDepartmentId,
     String instruction,
     LocalDateTime referredAt,
     LocalDate dueDate,
     LocalDateTime completedAt
             )
//    #TODO Relationships
{}
