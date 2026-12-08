package com.mftplus.correspondence.model;

import com.mftplus.correspondence.enums.RecipientType;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "letter_recipients")

@NoArgsConstructor
public class LetterRecipient extends BaseEntity{

    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;

    @Column(name = "department_id", nullable = false)
    private UUID departmentId;

    //todo: what is this?
    @Column(name = "external_recipient", nullable = false)
    private String externalRecipient;

    //todo: what is this?
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private RecipientType type;

    @Column(name = "read_at")
    private LocalDateTime readAt;

    @Column(name = "delivered_at", nullable = false)
    private LocalDateTime deliveredAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "letter_id", nullable = false)
    private Letter letter;

}
