package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.model.LetterCategory;
import com.mftplus.correspondence.repository.LetterCategoryRepository;
import com.mftplus.correspondence.service.LetterCategoryService;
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

    @Transactional
    @Override
    public Optional<LetterCategory> update(UUID uuid, LetterCategory request) {
        letterCategoryRepository.save(request);
        return letterCategoryRepository.findById(uuid);
    }

    @Override
    public List<LetterCategory> findAll() {
        return letterCategoryRepository.findAll();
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
}
