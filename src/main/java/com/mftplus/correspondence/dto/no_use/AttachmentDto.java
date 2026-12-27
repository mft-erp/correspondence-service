package com.mftplus.correspondence.dto.no_use;

public record AttachmentDto(
        String fileName,
        String storageKey,
        String contentType,
        Long fileSize
//    #TODO Relationships
) {}
