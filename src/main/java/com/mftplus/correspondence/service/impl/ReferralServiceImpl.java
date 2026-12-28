package com.mftplus.correspondence.service.impl;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.ReferralRequest;
import com.mftplus.correspondence.dto.response.ReferralResponse;
import com.mftplus.correspondence.mapper.ReferralMapper;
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
    private final ReferralMapper mapper;

    public ReferralServiceImpl(ReferralRepository referralRepository, ReferralMapper referralMapper) {
        this.referralRepository = referralRepository;
        this.mapper = referralMapper;
    }

    @Override
    @Transactional
    public ReferralResponse create(ReferralRequest request) {
        Referral referral = referralRepository.save(mapper.toEntity(request));
        return mapper.toResponse(referral);
    }

    @Transactional
    @Override
    public List<ReferralResponse> createAll(List<ReferralRequest> requests) {
        List<Referral> referrals = referralRepository.saveAll(mapper.toEntityList(requests));
        return mapper.toResponseList(referrals);
    }

    @Transactional
    @Override
    public Optional<ReferralResponse> update(UUID id, ReferralRequest request) {
        Referral referralRequest = mapper.toEntity(request);
        referralRequest.setId(id);
        referralRepository.save(referralRequest);
        return Optional.of(mapper.toResponse(referralRepository.findById(id).get()));
    }

    @Override
    public List<ReferralResponse> updateALL(List<UUID> ids, List<ReferralRequest> requests) {
        List<Referral> referralRequests = mapper.toEntityList(requests);
        return mapper.toResponseList(referralRepository.saveAll(referralRequests));
    }

    @Transactional
    @Override
    public void deleteById(UUID id) {
        referralRepository.deleteById(id);
    }

    @Transactional
    @Override
    public void deleteAllById(List<UUID> ids) {
        referralRepository.deleteAllById(ids);
    }

    @Override
    public Optional<ReferralResponse> findById(UUID id) {
        return Optional.of(mapper.toResponse(referralRepository.findById(id).get()));
    }

    @Override
    public List<ReferralResponse> findAll() {
        return mapper.toResponseList(referralRepository.findAll());
    }

//    #TODO page
    @Override
    public PageResponse<ReferralResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ReferralResponse> referrals = null;
        return PageResponse.from(referrals);
    }


}
