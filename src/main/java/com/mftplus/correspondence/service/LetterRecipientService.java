package com.mftplus.correspondence.service;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Attachment;
import com.mftplus.correspondence.model.LetterRecipient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface LetterRecipientService {

    //    GET ALL PAGE

    PageResponse<LetterRecipient> findAll(
            int page,
            int size,
            Boolean active);

//    GET ALL

    List<LetterRecipient> findAll();

//    GET BY ID

    Optional<LetterRecipient> findById(UUID id);

//    POST

    LetterRecipient create(LetterRecipient request);

//    PUT

    Optional<LetterRecipient> update(UUID id, LetterRecipient request);

    void deleteById(UUID id);
}
