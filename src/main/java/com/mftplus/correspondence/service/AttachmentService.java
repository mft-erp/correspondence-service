package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Attachment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface AttachmentService {

    //    POST

    Attachment create(Attachment request);

    //    POST ALL

    List<Attachment> createAll(List<Attachment> requests);

    //    PUT

    Optional<Attachment> update(UUID id, Attachment request);

    //    PUT ALL

    List<Attachment> updateALL(List<UUID> ids, List<Attachment> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<Attachment> findById(UUID id);

    //    GET ALL

    List<Attachment> findAll();

    //    GET ALL PAGE

    PageResponse<Attachment> findAll(int page, int size);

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
