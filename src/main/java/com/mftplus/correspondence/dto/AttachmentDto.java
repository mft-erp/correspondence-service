package com.mftplus.correspondence.dto;

public record AttachmentDto(
        String fileName,
        String storageKey,
        String contentType,
        Long fileSize
//    #TODO Relationships
) {}
