package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterHistory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public interface LetterHistoryService {

    //    POST

    LetterHistory create(LetterHistory request);

    //    POST ALL

    List<LetterHistory> createAll(List<LetterHistory> requests);

    //    PUT

    Optional<LetterHistory> update(UUID id, LetterHistory request);

    //    PUT ALL

    List<LetterHistory> updateALL(List<UUID> ids, List<LetterHistory> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<LetterHistory> findById(UUID id);

    //    GET ALL

    List<LetterHistory> findAll();

    //    GET ALL PAGE

    PageResponse<LetterHistory> findAll(int page, int size);

////    GET ALL PAGE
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
