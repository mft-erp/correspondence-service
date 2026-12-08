package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.model.Referral;
import com.mftplus.correspondence.repository.ReferralRepository;
import com.mftplus.correspondence.service.ReferralService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ReferralServiceImpl implements ReferralService {
    private final ReferralRepository referralRepository;

    public ReferralServiceImpl(ReferralRepository referralRepository){
        this.referralRepository = referralRepository;
    }

    @Override
    @Transactional
    public Referral create(Referral request) {
        return referralRepository.save(request);
    }

    @Override
    public Optional<Referral> findById(UUID id) {
        return referralRepository.findById(id);
    }

    @Override
    public List<Referral> findAll() {
        return referralRepository.findAll();
    }

    @Transactional
    @Override
    public Optional<Referral> update(UUID id, Referral request) {
        referralRepository.save(request);
        return referralRepository.findById(id);
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        referralRepository.deleteById(id);
    }
}
