package com.mftplus.correspondence.dto.request;

import com.mftplus.correspondence.enums.ReferralStatus;
import com.mftplus.correspondence.model.Letter;
import com.mftplus.correspondence.model.Referral;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.experimental.SuperBuilder;


import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record ReferralRequest(
        @NotNull
         UUID fromEmployeeId,

                @NotNull
 UUID toEmployeeId,

@NotNull
 UUID toDepartmentId,

@NotBlank
 String instruction,

@NotNull
 Instant referredAt,

@NotNull
 LocalDate dueDate,

@NotNull
 Instant completedAt,

@Enumerated(EnumType.STRING)
@NotNull
 ReferralStatus status,

@NotNull
 UUID letterId,


 Referral previousReferral,

//default initialize??
 List<Referral> nextReferral
) {
}
