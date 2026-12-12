package com.mftplus.correspondence.model;

import com.mftplus.correspondence.enums.RecipientType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "letter_recipients")
@NoArgsConstructor

@Getter
@Setter
@ToString(exclude = "letter")
@SuperBuilder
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
    private Instant readAt;

    @Column(name = "delivered_at", nullable = false)
    private Instant deliveredAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "letter_id", nullable = false)
    private Letter letter;

}
