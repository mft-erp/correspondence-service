package com.mftplus.correspondence.service.impl;

import com.mftplus.correspondence.model.Letter;
import com.mftplus.correspondence.repository.LetterRepository;
import com.mftplus.correspondence.service.LetterService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LetterServiceImpl implements LetterService {
    private final LetterRepository letterRepository;

    public LetterServiceImpl(LetterRepository letterRepository) {
        this.letterRepository = letterRepository;
    }

    @Transactional
    @Override
    public Letter create(Letter request) {
        return letterRepository.save(request);
    }

    @Transactional
    @Override
    public Optional<Letter> update(UUID uuid, Letter request) {
        letterRepository.save(request);
        return letterRepository.findById(uuid);
    }

    @Override
    public List<Letter> findAll() {
        return letterRepository.findAll();
    }

    @Override
    public Optional<Letter> findById(UUID uuid) {
        return letterRepository.findById(uuid);
    }

    @Transactional
    @Override
    public void delete(UUID uuid) {
        letterRepository.deleteById(uuid);

    }
}
