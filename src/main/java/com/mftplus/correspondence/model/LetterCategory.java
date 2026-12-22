package com.mftplus.correspondence.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "letter_Categories")
@NoArgsConstructor

@Getter
@Setter
@ToString(exclude = "letters")
@SuperBuilder

public class LetterCategory extends BaseEntity {

    @Column(name = "name",unique = true ,nullable = false, length = 30)
    private String name;

    @Column(name = "description", length = 200)
    private String description;

    @OneToMany(mappedBy = "letterCategory")
    @Builder.Default
    private List<Letter> letters = new ArrayList<>();
}
