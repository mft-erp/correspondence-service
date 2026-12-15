package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Referral;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface ReferralService {

    //    POST

    Referral create(Referral request);

    //    POST ALL

    List<Referral> createAll(List<Referral> requests);

    //    PUT

    Optional<Referral> update(UUID id, Referral request);

    //    PUT ALL

    List<Referral> updateALL(List<UUID> ids, List<Referral> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<Referral> findById(UUID id);

    //    GET ALL

    List<Referral> findAll();

    //    GET ALL PAGE

    PageResponse<Referral> findAll(int page, int size);

////    GET ALL PAGE
//
//    PageResponse<Referral> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    Referral patch(UUID id, Referral request);

}
