package com.mftplus.correspondence.dto;

import com.mftplus.correspondence.enums.Confidentiality;
import com.mftplus.correspondence.enums.LetterStatus;
import com.mftplus.correspondence.enums.Priority;

import java.time.LocalDate;
import java.util.UUID;

public class LetterDto {
    private String registrationNumber;
    private String subject;
    private String content;
    private LocalDate letterDate;
    private UUID senderEmployeeId;
    private UUID senderDepartmentId;
    private UUID createdByUserId;
    private String externalSender;
    private LetterStatus letterStatus;
    private Priority priority;
    private Confidentiality confidentiality;

//    #TODO Relationships


}
