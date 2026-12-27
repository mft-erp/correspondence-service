package com.mftplus.correspondence.dto.response;

import java.time.Instant;
import java.util.UUID;

public record ReferralResponce(
        UUID fromEmployeeId,
        UUID toEmployeeId,
        UUID toDepartmentId,
        String instruction,
        Instant referredAt,
        Instant dueDate,
        Instant completedAt

//    #TODO Relationships
) {
}
