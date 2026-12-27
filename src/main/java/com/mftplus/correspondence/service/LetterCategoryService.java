package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterCategory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface LetterCategoryService {

    //    POST

    LetterCategory create(LetterCategory request);

    //    POST ALL

    List<LetterCategory> createAll(List<LetterCategory> requests);

    //    PUT

    Optional<LetterCategory> update(UUID id, LetterCategory request);

    //    PUT ALL

    List<LetterCategory> updateALL(List<UUID> ids, List<LetterCategory> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<LetterCategory> findById(UUID id);

    //    GET ALL

    List<LetterCategory> findAll();

    //    GET ALL PAGE

    PageResponse<LetterCategory> findAll(int page, int size);

////    GET ALL PAGE
//
//    PageResponse<LetterCategory> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    LetterCategory patch(UUID id, LetterCategory request);

}
