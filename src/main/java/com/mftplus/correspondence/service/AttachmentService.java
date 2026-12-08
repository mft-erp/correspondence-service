package com.mftplus.correspondence.service;


import com.mftplus.correspondence.model.Attachment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface AttachmentService {
    Attachment create(Attachment request);

    Optional<Attachment> findById(UUID id);

    List<Attachment> findAll();

    Optional<Attachment> update(UUID id, Attachment request);

    void deleteById(UUID id);
}
