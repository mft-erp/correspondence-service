package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterCategoryRequest;
import com.mftplus.correspondence.dto.response.LetterCategoryResponse;
import com.mftplus.correspondence.mapper.LetterCategoryMapper;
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
    private final LetterCategoryMapper mapper;

    public LetterCategoryServiceImpl(LetterCategoryRepository letterCategoryRepository, LetterCategoryMapper letterCategoryMapper) {
        this.letterCategoryRepository = letterCategoryRepository;
        this.mapper = letterCategoryMapper;
    }

    @Transactional
    @Override
    public LetterCategoryResponse create(LetterCategoryRequest request) {
        LetterCategory letterCategory = letterCategoryRepository.save(mapper.toEntity(request));
        return mapper.toResponse(letterCategory);
    }

    @Override
    public List<LetterCategoryResponse> createAll(List<LetterCategoryRequest> requests) {
        List<LetterCategory> letterCategories = letterCategoryRepository.saveAll(mapper.toEntityList(requests));
        return mapper.toResponseList(letterCategories);
    }

    @Transactional
    @Override
    public Optional<LetterCategoryResponse> update(UUID id, LetterCategoryRequest request) {
        LetterCategory letterCategoryRequest = mapper.toEntity(request);
        letterCategoryRequest.setId(id);
        letterCategoryRepository.save(letterCategoryRequest);
        return Optional.of(mapper.toResponse(letterCategoryRepository.findById(id).get()));
    }

    @Override
    public List<LetterCategoryResponse> updateALL(List<UUID> ids, List<LetterCategoryRequest> requests) {
        List<LetterCategory> letterCategoryRequests = mapper.toEntityList(requests);
        int batchSize = requests.size();
        for (int i = 0; i <= batchSize - 1; i++) {
            letterCategoryRequests.get(i).setId(ids.get(i));
        }
        return mapper.toResponseList(letterCategoryRepository.saveAll(letterCategoryRequests));
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        letterCategoryRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        letterCategoryRepository.deleteAllById(ids);
    }

    @Override
    public Optional<LetterCategoryResponse> findById(UUID id) {
        return Optional.of(mapper.toResponse(letterCategoryRepository.findById(id).get()));
    }

    @Override
    public List<LetterCategoryResponse> findAll() {
        return mapper.toResponseList(letterCategoryRepository.findAll());
    }

    //TODO: ??
    @Override
    public PageResponse<LetterCategoryResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LetterCategoryResponse> letterCategories = null;// mapper.toResponseList(letterCategoryRepository.findAll(pageable));
        return PageResponse.from(letterCategories);
    }
}
