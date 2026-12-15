package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterCategory;
import com.mftplus.correspondence.repository.LetterCategoryRepository;
import com.mftplus.correspondence.service.LetterCategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LetterCategoryServiceImpl implements LetterCategoryService {
    private final LetterCategoryRepository letterCategoryRepository;

    public LetterCategoryServiceImpl(LetterCategoryRepository letterCategoryRepository) {
        this.letterCategoryRepository = letterCategoryRepository;
    }

    @Transactional
    @Override
    public LetterCategory create(LetterCategory request) {
        return letterCategoryRepository.save(request);
    }

    @Override
    public List<LetterCategory> createAll(List<LetterCategory> requests) {
        return letterCategoryRepository.saveAll(requests);
    }

    @Transactional
    @Override
    public Optional<LetterCategory> update(UUID uuid, LetterCategory request) {
        letterCategoryRepository.save(request);
        return letterCategoryRepository.findById(uuid);
    }

    @Override
    public List<LetterCategory> updateALL(List<UUID> ids, List<LetterCategory> requests) {
        return letterCategoryRepository.saveAll(requests);
    }

    @Override
    public List<LetterCategory> findAll() {
        return letterCategoryRepository.findAll();
    }

    @Override
    public PageResponse<LetterCategory> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LetterCategory> letterCategories = letterCategoryRepository.findAll(pageable);
        return PageResponse.from(letterCategories);
    }

    @Override
    public Optional<LetterCategory> findById(UUID uuid) {
        return letterCategoryRepository.findById(uuid);
    }

    @Transactional
    @Override
    public void deleteById(UUID uuid) {
        letterCategoryRepository.deleteById(uuid);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        letterCategoryRepository.deleteAllById(ids);
    }
}
