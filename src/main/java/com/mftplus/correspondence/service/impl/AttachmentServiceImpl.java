package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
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
    @Override
    public List<Attachment> createAll(List<Attachment> requests) {
        return attachmentRepository.saveAll(requests);
    }

    @Override
    public List<Attachment> updateALL(List<UUID> ids, List<Attachment> requests) {
        return attachmentRepository.saveAll(requests);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        attachmentRepository.deleteAllById(ids);
    }

    @Override
    public PageResponse<Attachment> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Attachment> attachments = attachmentRepository.findAll(pageable);
        return PageResponse.from(attachments);
    }

    private final AttachmentRepository attachmentRepository;

    public AttachmentServiceImpl(AttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }

    @Transactional
    @Override
    public Attachment create(Attachment request) {
        return attachmentRepository.save(request);
    }

    @Override
    public Optional<Attachment> findById(UUID id) {
        return attachmentRepository.findById(id);
    }

    @Override
    public List<Attachment> findAll() {
        return attachmentRepository.findAll();
    }

    @Transactional
    @Override
    public Optional<Attachment> update(UUID id, Attachment request) {
        attachmentRepository.save(request);
        return attachmentRepository.findById(id);
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        attachmentRepository.deleteById(id);
    }
}
