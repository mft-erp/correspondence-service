package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterHistory;
import com.mftplus.correspondence.repository.LetterHistoryRepository;
import com.mftplus.correspondence.service.LetterHistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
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

    @Override
    public List<LetterHistory> createAll(List<LetterHistory> requests) {
        return letterHistoryRepository.saveAll(requests);
    }

    @Transactional
    @Override
    public Optional<LetterHistory> update(UUID id, LetterHistory request) {
        letterHistoryRepository.save(request);
        return letterHistoryRepository.findById(id);
    }

    @Override
    public List<LetterHistory> updateALL(List<UUID> ids, List<LetterHistory> requests) {
        return letterHistoryRepository.saveAll(requests);
    }

    @Override
    public void deleteById(UUID id) {
        letterHistoryRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        letterHistoryRepository.deleteAllById(ids);
    }

    @Override
    public List<LetterHistory> findAll() {
        return letterHistoryRepository.findAll();
    }

    @Override
    public PageResponse<LetterHistory> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LetterHistory> letterHistories = letterHistoryRepository.findAll(pageable);
        return PageResponse.from(letterHistories);
    }

    @Override
    public Optional<LetterHistory> findById(UUID id) {
        return letterHistoryRepository.findById(id);
    }

}
