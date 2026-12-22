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

    @Column(name = "employee_id")
    private UUID employeeId;

    @Column(name = "department_id")
    private UUID departmentId;

    @Column(name = "external_recipient")
    private String externalRecipient;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private RecipientType type;

    @Column(name = "read_at")
    private Instant readAt;

    @Column(name = "delivered_at")
    private Instant deliveredAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "letter_id", nullable = false)
    private Letter letter;

}
