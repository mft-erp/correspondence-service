package com.mftplus.correspondence.model;

import com.mftplus.correspondence.enums.ReferralStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "referrals")
@NoArgsConstructor

@Getter
@Setter
@ToString(exclude = {"letter", "previousReferral", "nextReferrals"})
@SuperBuilder

public class Referral extends BaseEntity{

    @Column(name = "from_employee_id", nullable = false)
    private UUID fromEmployeeId;

    @Column(name = "to_employee_id", nullable = false)
    private UUID toEmployeeId;

    @Column(name = "to_department_id", nullable = false)
    private UUID toDepartmentId;

    @Column(name = "instruction", nullable = false)
    private String instruction;

    @Column(name = "referred_at", nullable = false)
    private Instant referredAt;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "completed_at", nullable = false)
    private Instant completedAt;

    //todo: what is this?
    @Enumerated(EnumType.STRING)
    @Column(name = "stock_applied", nullable = false)
    private ReferralStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "letter_id", nullable = false)
    private Letter letter;


    //todo: how does this work?
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "previous_referral_id")
    private Referral previousReferral;

    //todo: how does this work?
    @Builder.Default
    @OneToMany(mappedBy = "previousReferral")
    private List<Referral> nextReferrals = new ArrayList<>();
}
