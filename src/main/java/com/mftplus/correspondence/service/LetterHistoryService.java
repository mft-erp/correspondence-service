package com.mftplus.correspondence.service;


import com.mftplus.correspondence.model.LetterHistory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


//todo: ??
@Service
public interface LetterHistoryService {
    LetterHistory create(LetterHistory request);

    Optional<LetterHistory> update(UUID id, LetterHistory request);

    List<LetterHistory> findAll();

    Optional<LetterHistory> findById(UUID id);
    void delete(UUID id);
}
