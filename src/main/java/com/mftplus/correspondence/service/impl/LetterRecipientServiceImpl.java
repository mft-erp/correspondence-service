package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterRecipient;
import com.mftplus.correspondence.repository.LetterRecipientRepository;
import com.mftplus.correspondence.service.LetterRecipientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LetterRecipientServiceImpl implements LetterRecipientService {
    private final LetterRecipientRepository letterRecipientRepository;

    public LetterRecipientServiceImpl(LetterRecipientRepository letterRecipientRepository) {
        this.letterRecipientRepository = letterRecipientRepository;
    }

    @Transactional
    @Override
    public LetterRecipient create(LetterRecipient request) {
        return letterRecipientRepository.save(request);
    }

    @Override
    public List<LetterRecipient> createAll(List<LetterRecipient> requests) {
        return letterRecipientRepository.saveAll(requests);
    }


    @Transactional
    @Override
    public Optional<LetterRecipient> update(UUID id, LetterRecipient request) {
        letterRecipientRepository.save(request);
        return letterRecipientRepository.findById(id);
    }

    @Override
    public List<LetterRecipient> updateALL(List<UUID> ids, List<LetterRecipient> requests) {
        return letterRecipientRepository.saveAll(requests);
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        letterRecipientRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        letterRecipientRepository.deleteAllById(ids);
    }

    @Override
    public Optional<LetterRecipient> findById(UUID id) {
        return letterRecipientRepository.findById(id);
    }

    @Override
    public List<LetterRecipient> findAll() {
        return letterRecipientRepository.findAll();
    }

    //    #TODO page
//    @Override
//    public PageResponse<LetterRecipient> findAll(int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        Page<LetterRecipient> letterRecipients = letterRecipientRepository.findAll(pageable);
//        return PageResponse.from(letterRecipients);
//    }

}
