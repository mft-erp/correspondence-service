package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterRecipientRequest;
import com.mftplus.correspondence.dto.response.LetterRecipientResponse;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LetterRecipientService {

    //    POST

    LetterRecipientResponse create(LetterRecipientRequest request);

    //    POST ALL

    List<LetterRecipientResponse> createAll(List<LetterRecipientRequest> requests);

    //    PUT

    Optional<LetterRecipientResponse> update(UUID id, LetterRecipientRequest request);

    //    PUT ALL

    List<LetterRecipientResponse> updateALL(List<UUID> ids, List<LetterRecipientRequest> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<LetterRecipientResponse> findById(UUID id);

    //    GET ALL

    List<LetterRecipientResponse> findAll();

    //    GET ALL PAGE

    PageResponse<LetterRecipientResponse> findAll(int page, int size);

////    GET ALL PAGE NOT MAIN
//
//    PageResponse<LetterRecipientResponse> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    LetterRecipient patch(UUID id, LetterRecipientRequest request);

}
