package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.model.LetterRecipient;
import com.mftplus.correspondence.repository.LetterRecipientRepository;
import com.mftplus.correspondence.service.LetterRecipientService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LetterRecipientServiceImpl implements LetterRecipientService {
    private final LetterRecipientRepository letterRecipientRepository;

    public LetterRecipientServiceImpl(LetterRecipientRepository letterRecipientRepository){
        this.letterRecipientRepository = letterRecipientRepository;
    }

    @Transactional
    @Override
    public LetterRecipient create(LetterRecipient request) {
        return letterRecipientRepository.save(request);
    }

    @Override
    public Optional<LetterRecipient> findById(UUID id) {
        return letterRecipientRepository.findById(id);
    }

    @Override
    public List<LetterRecipient> findAll() {
        return letterRecipientRepository.findAll();
    }

    @Transactional
    @Override
    public Optional<LetterRecipient> update(UUID id, LetterRecipient request) {
        letterRecipientRepository.save(request);
        return letterRecipientRepository.findById(id);
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        letterRecipientRepository.deleteById(id);
    }
}
