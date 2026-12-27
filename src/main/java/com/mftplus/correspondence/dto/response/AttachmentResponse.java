package com.mftplus.correspondence.dto.response;

public record AttachmentResponse(
        String fileName,
        String storageKey,
        String contentType,
        Long fileSize
//    #TODO Relationships
) {
}
