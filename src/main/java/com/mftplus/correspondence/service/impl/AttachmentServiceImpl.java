package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.AttachmentRequest;
import com.mftplus.correspondence.dto.response.AttachmentResponse;
import com.mftplus.correspondence.mapper.AttachmentMapper;
import com.mftplus.correspondence.model.Attachment;
import com.mftplus.correspondence.repository.AttachmentRepository;
import com.mftplus.correspondence.service.AttachmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AttachmentServiceImpl implements AttachmentService {
    private final AttachmentRepository attachmentRepository;
    private final AttachmentMapper mapper;

    public AttachmentServiceImpl(AttachmentRepository attachmentRepository, AttachmentMapper attachmentMapper) {
        this.attachmentRepository = attachmentRepository;
        this.mapper = attachmentMapper;
    }

    @Transactional
    @Override
    public AttachmentResponse create(AttachmentRequest request) {
        Attachment attachment = attachmentRepository.save(mapper.toEntity(request));
        return mapper.toResponse(attachment);
    }

    @Override
    public List<AttachmentResponse> createAll(List<AttachmentRequest> requests) {
        List<Attachment> attachments = attachmentRepository.saveAll(mapper.toEntityList(requests));
        return mapper.toResponseList(attachments);
    }

    @Transactional
    @Override
    public Optional<AttachmentResponse> update(UUID id, AttachmentRequest request) {
        Attachment attachmentRequest = mapper.toEntity(request);
        attachmentRequest.setId(id);
        attachmentRepository.save(attachmentRequest);
        return Optional.of(mapper.toResponse(attachmentRepository.findById(id).get()));
    }

    @Override
    public List<AttachmentResponse> updateALL(List<UUID> ids, List<AttachmentRequest> requests) {
        List<Attachment> attachmentRequests = mapper.toEntityList(requests);
        int batchSize = requests.size();
        for (int i = 0; i <= batchSize - 1; i++) {
            attachmentRequests.get(i).setId(ids.get(i));
        }
        return mapper.toResponseList(attachmentRepository.saveAll(attachmentRequests));
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        attachmentRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        attachmentRepository.deleteAllById(ids);
    }

    @Override
    public Optional<AttachmentResponse> findById(UUID id) {
        return Optional.of(mapper.toResponse(attachmentRepository.findById(id).get()));
    }

    @Override
    public List<AttachmentResponse> findAll() {
        return mapper.toResponseList(attachmentRepository.findAll());
    }

    //TODO: ??
    @Override
    public PageResponse<AttachmentResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<AttachmentResponse> attachments = null;// mapper.toResponseList(attachmentRepository.findAll(pageable));
        return PageResponse.from(attachments);
    }


}
