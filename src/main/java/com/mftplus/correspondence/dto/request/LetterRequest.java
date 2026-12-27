package com.mftplus.correspondence.dto.request;

import com.mftplus.correspondence.enums.Confidentiality;
import com.mftplus.correspondence.enums.LetterStatus;
import com.mftplus.correspondence.enums.LetterType;
import com.mftplus.correspondence.enums.Priority;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


import java.time.Instant;
import java.util.UUID;

public record LetterRequest(
        @NotBlank @Size(max = 30)
        String registrationNumber,

        @NotBlank @Size(max = 250)
        String subject,

        @NotBlank @Size(max = 500)
        String content,

        @NotNull
        Instant letterDate,

        @NotNull
        UUID senderEmployeeId,

        @NotNull
        UUID senderDepartmentId,

        @NotNull
        UUID createdByUserId,

        @NotBlank @Size(max = 30)
        String externalSender,

        @Enumerated(EnumType.STRING)
        @NotBlank @Size(max = 30)
        LetterType type,

        @Enumerated(EnumType.STRING)
        @NotBlank @Size(max = 30)
        LetterStatus status,

//default initialize??
        @Enumerated(EnumType.STRING)
        @NotBlank @Size(max = 10)
        Priority priority,

        @Enumerated(EnumType.STRING)
        @NotBlank @Size(max = 13)
        Confidentiality confidentiality,


        UUID letterCategoryId,


        UUID replyToLetterId

// ??
// List<Letter> replies =  new ArrayList<>();

// ??
// List<LetterRecipient> recipients = new ArrayList<>();

// ??
// List<Referral> referrals = new ArrayList<>();

// ??
// List<Attachment> attachments = new ArrayList<>();

// ??
// List<LetterHistory> histories = new ArrayList<>();
) {
}
