package com.mftplus.correspondence.service.impl;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterRequest;
import com.mftplus.correspondence.dto.response.LetterResponse;
import com.mftplus.correspondence.mapper.LetterMapper;
import com.mftplus.correspondence.model.Letter;
import com.mftplus.correspondence.repository.LetterRepository;
import com.mftplus.correspondence.service.LetterService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LetterServiceImpl implements LetterService {
    private final LetterRepository letterRepository;
    private final LetterMapper mapper;

    public LetterServiceImpl(LetterRepository letterRepository, LetterMapper letterMapper) {
        this.letterRepository = letterRepository;
        this.mapper = letterMapper;
    }

    @Transactional
    @Override
    public LetterResponse create(LetterRequest request) {
        Letter letter = letterRepository.save(mapper.toEntity(request));
        return mapper.toResponse(letter);
    }

    @Override
    public List<LetterResponse> createAll(List<LetterRequest> requests) {
        List<Letter> letters = letterRepository.saveAll(mapper.toEntityList(requests));
        return mapper.toResponseList(letters);
    }

    @Transactional
    @Override
    public Optional<LetterResponse> update(UUID id, LetterRequest request) {
        Letter letterRequest = mapper.toEntity(request);
        letterRequest.setId(id);
        letterRepository.save(letterRequest);
        return Optional.of(mapper.toResponse(letterRepository.findById(id).get()));
    }

    @Override
    public List<LetterResponse> updateALL(List<UUID> ids, List<LetterRequest> requests) {
        List<Letter> lettersRequests = mapper.toEntityList(requests);
    return mapper.toResponseList(letterRepository.saveAll(lettersRequests));
    }

    @Override
    public void deleteById(UUID id) {
        letterRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        letterRepository.deleteAllById(ids);
    }

    @Override
    public Optional<LetterResponse> findById(UUID id) {
        return Optional.of(mapper.toResponse(letterRepository.findById(id).get()));
    }

    @Override
    public List<LetterResponse> findAll() {
        return mapper.toResponseList(letterRepository.findAll());
    }

//    #TODO page not done
    @Override
    public PageResponse<LetterResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LetterResponse> letters = null;
        return PageResponse.from(letters);
    }
}
