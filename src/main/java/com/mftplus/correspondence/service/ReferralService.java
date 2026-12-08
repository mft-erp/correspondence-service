package com.mftplus.correspondence.service;


import com.mftplus.correspondence.model.Referral;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface ReferralService {
    Referral create(Referral request);

    Optional<Referral> findById(UUID id);

    List<Referral> findAll();

    Optional<Referral> update(UUID id, Referral request);

    void deleteById(UUID id);
}
