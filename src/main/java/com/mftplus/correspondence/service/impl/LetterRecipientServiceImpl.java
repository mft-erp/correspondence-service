package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterRecipientRequest;
import com.mftplus.correspondence.dto.response.LetterRecipientResponse;
import com.mftplus.correspondence.mapper.LetterRecipientMapper;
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
    private final LetterRecipientMapper mapper;

    public LetterRecipientServiceImpl(LetterRecipientRepository letterRecipientRepository, LetterRecipientMapper letterRecipientMapper) {
        this.letterRecipientRepository = letterRecipientRepository;
        this.mapper = letterRecipientMapper;
    }

    @Transactional
    @Override
    public LetterRecipientResponse create(LetterRecipientRequest request) {
        LetterRecipient letterRecipient = letterRecipientRepository.save(mapper.toEntity(request));
        return mapper.toResponse(letterRecipient);
    }

    @Transactional
    @Override
    public List<LetterRecipientResponse> createAll(List<LetterRecipientRequest> requests) {
        List<LetterRecipient> letterRecipients = letterRecipientRepository.saveAll(mapper.toEntityList(requests));
        return mapper.toResponseList(letterRecipients);
    }


    @Transactional
    @Override
    public Optional<LetterRecipientResponse> update(UUID id, LetterRecipientRequest request) {
        LetterRecipient letterRecipient = mapper.toEntity(request);
        letterRecipient.setId(id);
        letterRecipientRepository.save(letterRecipient);
        return Optional.of(mapper.toResponse(letterRecipientRepository.findById(id).get()));
    }

//    #TODO not done
    @Transactional
    @Override
    public List<LetterRecipientResponse> updateALL(List<UUID> ids, List<LetterRecipientRequest> requests) {
        List<LetterRecipient> letterRecipients = mapper.toEntityList(requests);
        return mapper.toResponseList(letterRecipientRepository.saveAll(letterRecipients));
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
    public Optional<LetterRecipientResponse> findById(UUID id) {
        return Optional.of(mapper.toResponse(letterRecipientRepository.findById(id).get()));
    }

    @Override
    public List<LetterRecipientResponse> findAll() {
        return mapper.toResponseList(letterRecipientRepository.findAll());
    }

//       #TODO page not done
    @Override
    public PageResponse<LetterRecipientResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LetterRecipientResponse> letterRecipients = null;
        return PageResponse.from(letterRecipients);
    }

}
