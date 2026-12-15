package com.mftplus.correspondence.service;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Letter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface LetterService {

    //    POST

    Letter create(Letter request);

    //    POST ALL

    List<Letter> createAll(List<Letter> requests);

    //    PUT

    Optional<Letter> update(UUID id, Letter request);

    //    PUT ALL

    List<Letter> updateALL(List<UUID> ids, List<Letter> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<Letter> findById(UUID id);

    //    GET ALL

    List<Letter> findAll();

    //    GET ALL PAGE

    PageResponse<Letter> findAll(int page, int size);

////    GET ALL PAGE
//
//    PageResponse<Letter> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    Letter patch(UUID id, Letter request);

}
