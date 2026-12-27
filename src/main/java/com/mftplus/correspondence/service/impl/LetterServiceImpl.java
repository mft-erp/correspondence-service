package com.mftplus.correspondence.service.impl;

import com.mftplus.correspondence.dto.PageResponse;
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

    public LetterServiceImpl(LetterRepository letterRepository) {
        this.letterRepository = letterRepository;
    }

    @Transactional
    @Override
    public Letter create(Letter request) {
        return letterRepository.save(request);
    }

    @Override
    public List<Letter> createAll(List<Letter> requests) {
        return letterRepository.saveAll(requests);
    }

    @Transactional
    @Override
    public Optional<Letter> update(UUID uuid, Letter request) {
        letterRepository.save(request);
        return letterRepository.findById(uuid);
    }

    @Override
    public List<Letter> updateALL(List<UUID> ids, List<Letter> requests) {
        return letterRepository.saveAll(requests);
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
    public Optional<Letter> findById(UUID uuid) {
        return letterRepository.findById(uuid);
    }

    @Override
    public List<Letter> findAll() {
        return letterRepository.findAll();
    }

//    #TODO page
//    @Override
//    public PageResponse<Letter> findAll(int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        Page<Letter> letters = letterRepository.findAll(pageable);
//        return PageResponse.from(letters);
//    }



}
