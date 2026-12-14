package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterHistory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public interface LetterHistoryService {

    //    GET ALL PAGE

    PageResponse<LetterHistory> findAll(
            int page,
            int size,
            Boolean active);

    //    GET ALL

    List<LetterHistory> findAll();

    //    GET BY ID

    Optional<LetterHistory> findById(UUID id);

    //    POST

    LetterHistory create(LetterHistory request);

    //    PUT

    Optional<LetterHistory> update(UUID id, LetterHistory request);

    //    PATCH

    LetterHistory patch(UUID id, LetterHistory request);

//    DELETEALL

    void deleteAll();

//    DELETE

    void deleteById(UUID id);
}
