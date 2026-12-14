package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Referral;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface ReferralService {

    //    GET ALL PAGE

    PageResponse<Referral> findAll(
            int page,
            int size,
            Boolean active);

//    GET ALL

    List<Referral> findAll();

//    GET BY ID

    Optional<Referral> findById(UUID id);

//    POST

    Referral create(Referral request);

//    PUT

    Optional<Referral> update(UUID id, Referral request);

//    PATCH

    Referral patch(UUID id, Referral request);

//    DELETEALL

    void deleteAll();

//    DELETE

    void deleteById(UUID id);
}
