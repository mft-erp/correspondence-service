package com.mftplus.correspondence.dto;

import com.mftplus.correspondence.enums.LetterAction;

import java.time.LocalDateTime;
import java.util.UUID;

public class LetterHistoryDto {
    private UUID actorUserId;
    private LetterAction action;
    private String description;
    private LocalDateTime occurredAt;

//    TODO Relationships


}
