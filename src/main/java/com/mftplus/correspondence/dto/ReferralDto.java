package com.mftplus.correspondence.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class ReferralDto {
    private UUID fromEmployeeId;
    private UUID toEmployeeId;
    private UUID toDepartmentId;
    private String instruction;
    private LocalDateTime referredAt;
    private LocalDate dueDate;
    private LocalDateTime completedAt;

//    #TODO Relationships


}
