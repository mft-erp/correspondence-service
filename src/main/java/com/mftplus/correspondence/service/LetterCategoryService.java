package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterCategory;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LetterCategoryService {

    //    GET ALL PAGE

    PageResponse<LetterCategory> findAll(
            int page,
            int size,
            Boolean active);

//    GET ALL

    List<LetterCategory> findAll();

    //    GET BY ID

    Optional<LetterCategory> findById(UUID uuid);

//    POST

    LetterCategory create(LetterCategory request);

//    PUT

    Optional<LetterCategory> update(UUID uuid, LetterCategory request);

//    PATCH

    LetterCategory patch(UUID uuid, LetterCategory request);

//    DELETE ALL

    void deleteAll();

//    DELETE

    void deleteById(UUID uuid);
}
