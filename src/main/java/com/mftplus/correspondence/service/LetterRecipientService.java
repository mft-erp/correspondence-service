package com.mftplus.correspondence.service;


import com.mftplus.correspondence.model.LetterRecipient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface LetterRecipientService {
    LetterRecipient create(LetterRecipient request);

    Optional<LetterRecipient> findById(UUID id);

    List<LetterRecipient> findAll();

    Optional<LetterRecipient> update(UUID id, LetterRecipient request);

    void deleteById(UUID id);
}
