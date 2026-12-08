package com.mftplus.correspondence.model;

import com.mftplus.correspondence.model.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Entity
@Table(name = "letter_Categories")
@NoArgsConstructor

@ToString(exclude = "letters")

public class LetterCategory extends BaseEntity {

    @Column(name = "name",unique = true ,nullable = false, length = 30)
    String name;

    @Column(name = "description", length = 200)
    String description;

    @OneToMany(mappedBy = "letterCategory")
    @Builder.Default
    private List<Letter> letters = new ArrayList<>();
}
