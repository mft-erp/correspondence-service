package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.AttachmentRequest;
import com.mftplus.correspondence.dto.response.AttachmentResponse;
import com.mftplus.correspondence.model.Attachment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AttachmentService {

    //    POST

    AttachmentResponse create(AttachmentRequest request);

    //    POST ALL

    List<AttachmentResponse> createAll(List<AttachmentRequest> requests);

    //    PUT

    Optional<AttachmentResponse> update(UUID id, AttachmentRequest request);

    //    PUT ALL

    List<AttachmentResponse> updateALL(List<UUID> ids, List<AttachmentRequest> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<AttachmentResponse> findById(UUID id);

    //    GET ALL

    List<AttachmentResponse> findAll();

    //    GET ALL PAGE

    PageResponse<AttachmentResponse> findAll(int page, int size);

////    GET ALL PAGE
//
//    PageResponse<Attachment> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    Attachment patch(UUID id, Attachment request);

}
