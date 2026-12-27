package com.mftplus.correspondence.dto.response;

import com.mftplus.correspondence.enums.Confidentiality;
import com.mftplus.correspondence.enums.LetterStatus;
import com.mftplus.correspondence.enums.Priority;

import java.time.Instant;
import java.util.UUID;

public record LetterResponce(
        String registrationNumber,
        String subject,
        String content,
        Instant letterDate,
        UUID senderEmployeeId,
        UUID senderDepartmentId,
        UUID createdByUserId,
        String externalSender,
        LetterStatus letterStatus,
        Priority priority,
        Confidentiality confidentiality
//    #TODO Relationships
) {
}
