package com.mftplus.correspondence.service;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterRequest;
import com.mftplus.correspondence.dto.response.LetterResponse;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LetterService {

    //    POST

    LetterResponse create(LetterRequest request);

    //    POST ALL

    List<LetterResponse> createAll(List<LetterRequest> requests);

    //    PUT

    Optional<LetterResponse> update(UUID id, LetterRequest request);

    //    PUT ALL

    List<LetterResponse> updateALL(List<UUID> ids, List<LetterRequest> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<LetterResponse> findById(UUID id);

    //    GET ALL

    List<LetterResponse> findAll();

    //    GET ALL PAGE

    PageResponse<LetterResponse> findAll(int page, int size);

////    GET ALL PAGE NOT MAIN
//
//    PageResponse<LetterResponse> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    LetterResponse patch(UUID id, LetterRequest request);

}
