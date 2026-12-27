package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterHistoryRequest;
import com.mftplus.correspondence.dto.response.LetterHistoryResponse;
import com.mftplus.correspondence.mapper.LetterHistoryMapper;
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
    private final LetterHistoryMapper mapper;

    public LetterHistoryServiceImpl(LetterHistoryRepository letterHistoryRepository, LetterHistoryMapper mapper) {
        this.letterHistoryRepository = letterHistoryRepository;
        this.mapper = mapper;
    }

    @Transactional
    @Override
    public LetterHistoryResponse create(LetterHistoryRequest request) {
        LetterHistory letterHistory = letterHistoryRepository.save(mapper.toEntity(request));
        return mapper.toResponse(letterHistory);
    }

    @Override
    public List<LetterHistoryResponse> createAll(List<LetterHistoryRequest> requests) {
        List<LetterHistory> letterHistories = letterHistoryRepository.saveAll(mapper.toEntityList(requests));
        return mapper.toResponseList(letterHistories);
    }

    @Transactional
    @Override
    public Optional<LetterHistoryResponse> update(UUID id, LetterHistoryRequest request) {
        LetterHistory letterHistoryRequest = mapper.toEntity(request);
        letterHistoryRequest.setId(id);
        letterHistoryRepository.save(letterHistoryRequest);
        return Optional.of(mapper.toResponse(letterHistoryRepository.findById(id).get()));
    }

    @Override
    public List<LetterHistoryResponse> updateALL(List<UUID> ids, List<LetterHistoryRequest> requests) {
        List<LetterHistory> letterHistoryRequests = mapper.toEntityList(requests);
        int batchSize = requests.size();
        for (int i = 0; i <= batchSize - 1; i++) {
            letterHistoryRequests.get(i).setId(ids.get(i));
        }
        return mapper.toResponseList(letterHistoryRepository.saveAll(letterHistoryRequests));
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        letterHistoryRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        letterHistoryRepository.deleteAllById(ids);
    }

    @Override
    public Optional<LetterHistoryResponse> findById(UUID id) {
        return Optional.of(mapper.toResponse(letterHistoryRepository.findById(id).get()));
    }

    @Override
    public List<LetterHistoryResponse> findAll() {
        return mapper.toResponseList(letterHistoryRepository.findAll());
    }

    //TODO: ??
    @Override
    public PageResponse<LetterHistoryResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LetterHistoryResponse> letterHistories = null;// mapper.toResponseList(letterHistoryRepository.findAll(pageable));
        return PageResponse.from(letterHistories);
    }
}
