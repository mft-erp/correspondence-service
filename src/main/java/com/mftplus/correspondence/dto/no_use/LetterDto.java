package com.mftplus.correspondence.dto.no_use;

import com.mftplus.correspondence.enums.Confidentiality;
import com.mftplus.correspondence.enums.LetterStatus;
import com.mftplus.correspondence.enums.Priority;

import java.time.LocalDate;
import java.util.UUID;

public record LetterDto (
     String registrationNumber,
     String subject,
     String content,
     LocalDate letterDate,
     UUID senderEmployeeId,
     UUID senderDepartmentId,
     UUID createdByUserId,
     String externalSender,
     LetterStatus letterStatus,
     Priority priority,
     Confidentiality confidentiality
)
//    #TODO Relationships


{}
