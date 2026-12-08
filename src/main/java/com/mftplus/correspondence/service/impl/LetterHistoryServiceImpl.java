package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.model.LetterHistory;
import com.mftplus.correspondence.repository.LetterHistoryRepository;
import com.mftplus.correspondence.service.LetterHistoryService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LetterHistoryServiceImpl implements LetterHistoryService {
    private final LetterHistoryRepository letterHistoryRepository;

    public LetterHistoryServiceImpl(LetterHistoryRepository letterHistoryRepository) {
        this.letterHistoryRepository = letterHistoryRepository;
    }

    @Transactional
    @Override
    public LetterHistory create(LetterHistory request) {
        return letterHistoryRepository.save(request);
    }

    @Transactional
    @Override
    public Optional<LetterHistory> update(UUID id, LetterHistory request) {
        letterHistoryRepository.save(request);
        return letterHistoryRepository.findById(id);
    }

    @Override
    public List<LetterHistory> findAll() {
        return letterHistoryRepository.findAll();
    }

    @Override
    public Optional<LetterHistory> findById(UUID id) {
        return letterHistoryRepository.findById(id);
    }

    @Transactional
    @Override
    public void delete(UUID id) {
        letterHistoryRepository.deleteById(id);
    }
}
