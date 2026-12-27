package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterHistoryRequest;
import com.mftplus.correspondence.dto.response.LetterHistoryResponse;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface LetterHistoryService {

    //    POST

    LetterHistoryResponse create(LetterHistoryRequest request);

    //    POST ALL

    List<LetterHistoryResponse> createAll(List<LetterHistoryRequest> requests);

    //    PUT

    Optional<LetterHistoryResponse> update(UUID id, LetterHistoryRequest request);

    //    PUT ALL

    List<LetterHistoryResponse> updateALL(List<UUID> ids, List<LetterHistoryRequest> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<LetterHistoryResponse> findById(UUID id);

    //    GET ALL

    List<LetterHistoryResponse> findAll();

    //    GET ALL PAGE

    PageResponse<LetterHistoryResponse> findAll(int page, int size);

////    GET ALL PAGE NOT MAIN
//
//    PageResponse<LetterHistory> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    LetterHistory patch(UUID id, LetterHistory request);

}
