package com.mftplus.correspondence.model;

import com.mftplus.correspondence.enums.Confidentiality;
import com.mftplus.correspondence.enums.LetterStatus;
import com.mftplus.correspondence.enums.LetterType;
import com.mftplus.correspondence.enums.Priority;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "letters")
@NoArgsConstructor

@Getter
@Setter
@ToString(exclude = {"recipients", "referrals", "attachments",
        "histories", "replies", "replyTo", "letterCategory"})
@SuperBuilder
public class Letter extends BaseEntity {

    @Column(name = "registration_number", nullable = false, length = 30)
    private String registrationNumber;

    @Column(name = "subject", nullable = false, length = 30)
    private String subject;

    @Column(name = "content", nullable = false, length = 500)
    private String content;

    @Column(name = "letter_date", nullable = false)
    private LocalDate letterDate;

    @Column(name = "sender_employeeId", nullable = false, length = 30)
    private UUID senderEmployeeId;

    @Column(name = "sender_departmentId", nullable = false, length = 30)
    private UUID senderDepartmentId;

    @Column(name = "createdBy_UserId", nullable = false, updatable = false, length = 30)
    private UUID createdByUserId;

    @Column(name = "externalsender", nullable = false, length = 30)
    private String externalSender;

    @Enumerated(EnumType.STRING)
    @Column(name = "letter_type", nullable = false, length = 30)
    private LetterType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "letter_status", nullable = false, length = 30)
    private LetterStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", length = 10)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "confidentiality", length = 10)
    private Confidentiality confidentiality;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private LetterCategory letterCategory;

    @ManyToOne()
    @JoinColumn(name = "reply_to_id")
    private Letter replyTo;

    @OneToMany(mappedBy = "replyTo")
    @Builder.Default
    private List<Letter> replies =  new ArrayList<>();

    @OneToMany(mappedBy = "letter", cascade = CascadeType.ALL,  orphanRemoval = true)
    @Builder.Default
    private List<LetterRecipient> recipients = new ArrayList<>();

    @OneToMany(mappedBy = "letter", cascade = CascadeType.ALL,  orphanRemoval = true)
    @Builder.Default
    private List<Referral> referrals = new ArrayList<>();

    @OneToMany(mappedBy = "letter", cascade = CascadeType.ALL,  orphanRemoval = true)
    @Builder.Default
    private List<Attachment> attachments = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "letter", cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<LetterHistory> histories = new ArrayList<>();

}
