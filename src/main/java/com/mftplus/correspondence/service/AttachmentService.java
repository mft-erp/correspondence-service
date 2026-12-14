package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Attachment;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface AttachmentService {

//    GET ALL PAGE

    PageResponse<Attachment> findAll(
            int page,
            int size,
            Boolean active);

//    GET ALL

    List<Attachment> findAll();

//    GET BY ID

    Optional<Attachment> findById(UUID uuid);

//    POST

    Attachment create(Attachment request);

//    PUT

    Optional<Attachment> update(UUID uuid, Attachment request);

//    PATCH

    Attachment patch(UUID uuid, Attachment request);

//    DELETE ALL

    void deleteAll();

//    DELETE

    void deleteById(UUID uuid);
}
