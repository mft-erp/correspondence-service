package com.mftplus.correspondence.service;


import com.mftplus.correspondence.model.Letter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface LetterService {
    Letter create(Letter request);

    Optional<Letter> update(UUID uuid,Letter request);

    List<Letter> findAll();

    Optional<Letter> findById(UUID uuid);

    void delete(UUID uuid);
}
