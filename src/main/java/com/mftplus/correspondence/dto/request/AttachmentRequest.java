package com.mftplus.correspondence.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AttachmentRequest(
        @NotBlank
        String fileName,

        @NotBlank
        String storageKey,

        @NotBlank
        String contentType,

        @NotNull
        @Min(0)
        Long fileSize,


        @NotNull
        UUID letterId
) {
}
