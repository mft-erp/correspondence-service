package com.mftplus.correspondence.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record LetterCategoryRequest(
        @NotBlank @Size(max = 30)
         String name,

        @NotBlank @Size(max = 200)
 String description

// ??
// List<Letter> letters = new ArrayList<>();
) {
}
