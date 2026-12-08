package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.model.Attachment;
import com.mftplus.correspondence.repository.AttachmentRepository;
import com.mftplus.correspondence.service.AttachmentService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class AttachmentServiceImpl implements AttachmentService {
    private final AttachmentRepository attachmentRepository;

    public AttachmentServiceImpl(AttachmentRepository attachmentRepository){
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
