package com.mftplus.correspondence.service;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Attachment;
import com.mftplus.correspondence.model.Letter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface LetterService {

    //    GET ALL PAGE

    PageResponse<Letter> findAll(
            int page,
            int size,
            Boolean active);

    //    GET ALL

    List<Letter> findAll();

    //    GET BY ID

    Optional<Letter> findById(UUID uuid);

//    POST

    Letter create(Letter request);

//    PUT

    Optional<Letter> update(UUID uuid,Letter request);

//    PATCH

    Letter patch(UUID uuid,Letter request);

//    DELETE ALL

    void deleteAll();

//    DELETE

    void delete(UUID uuid);
}
