package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterRecipient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface LetterRecipientService {

    //    POST

    LetterRecipient create(LetterRecipient request);

    //    POST ALL

    List<LetterRecipient> createAll(List<LetterRecipient> requests);

    //    PUT

    Optional<LetterRecipient> update(UUID id, LetterRecipient request);

    //    PUT ALL

    List<LetterRecipient> updateALL(List<UUID> ids, List<LetterRecipient> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<LetterRecipient> findById(UUID id);

    //    GET ALL

    List<LetterRecipient> findAll();

    //    GET ALL PAGE

    PageResponse<LetterRecipient> findAll(int page, int size);

////    GET ALL PAGE
//
//    PageResponse<LetterRecipient> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    LetterRecipient patch(UUID id, LetterRecipient request);

}
