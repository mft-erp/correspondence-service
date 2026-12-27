package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Referral;
import com.mftplus.correspondence.repository.ReferralRepository;
import com.mftplus.correspondence.service.ReferralService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReferralServiceImpl implements ReferralService {
    private final ReferralRepository referralRepository;

    public ReferralServiceImpl(ReferralRepository referralRepository) {
        this.referralRepository = referralRepository;
    }

    @Override
    @Transactional
    public Referral create(Referral request) {
        return referralRepository.save(request);
    }

    @Override
    public List<Referral> createAll(List<Referral> requests) {
        return referralRepository.saveAll(requests);
    }

    @Transactional
    @Override
    public Optional<Referral> update(UUID id, Referral request) {
        referralRepository.save(request);
        return referralRepository.findById(id);
    }

    @Override
    public List<Referral> updateALL(List<UUID> ids, List<Referral> requests) {
        return referralRepository.saveAll(requests);
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        referralRepository.deleteById(id);
    }

    @Override
    public void deleteAllById(List<UUID> ids) {
        referralRepository.deleteAllById(ids);
    }

    @Override
    public Optional<Referral> findById(UUID id) {
        return referralRepository.findById(id);
    }

    @Override
    public List<Referral> findAll() {
        return referralRepository.findAll();
    }


//    #TODO page
//    @Override
//    public PageResponse<Referral> findAll(int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        Page<Referral> referrals = referralRepository.findAll(pageable);
//        return PageResponse.from(referrals);
//    }


}
