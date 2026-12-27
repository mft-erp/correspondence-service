package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterCategoryRequest;
import com.mftplus.correspondence.dto.response.LetterCategoryResponse;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LetterCategoryService {

    //    POST

    LetterCategoryResponse create(LetterCategoryRequest request);

    //    POST ALL

    List<LetterCategoryResponse> createAll(List<LetterCategoryRequest> requests);

    //    PUT

    Optional<LetterCategoryResponse> update(UUID id, LetterCategoryRequest request);

    //    PUT ALL

    List<LetterCategoryResponse> updateALL(List<UUID> ids, List<LetterCategoryRequest> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<LetterCategoryResponse> findById(UUID id);

    //    GET ALL

    List<LetterCategoryResponse> findAll();

    //    GET ALL PAGE

    PageResponse<LetterCategoryResponse> findAll(int page, int size);

////    GET ALL PAGE NOT MAIN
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
