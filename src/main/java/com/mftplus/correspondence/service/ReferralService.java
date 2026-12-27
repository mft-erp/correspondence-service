package com.mftplus.correspondence.service;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.ReferralRequest;
import com.mftplus.correspondence.dto.response.ReferralResponse;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReferralService {

    //    POST

    ReferralResponse create(ReferralRequest request);

    //    POST ALL

    List<ReferralResponse> createAll(List<ReferralRequest> requests);

    //    PUT

    Optional<ReferralResponse> update(UUID id, ReferralRequest request);

    //    PUT ALL

    List<ReferralResponse> updateALL(List<UUID> ids, List<ReferralRequest> requests);

    //    DELETE

    void deleteById(UUID id);

    //    DELETE ALL

    void deleteAllById(List<UUID> ids);

    //    GET BY ID

    Optional<ReferralResponse> findById(UUID id);

    //    GET ALL

    List<ReferralResponse> findAll();

    //    GET ALL PAGE

    PageResponse<ReferralResponse> findAll(int page, int size);

////    GET ALL PAGE NOT MAIN
//
//    PageResponse<ReferralResponse> findAll(
//            int page,
//            int size,
//            Boolean active);
//
////    PATCH
//
//    Referral patch(UUID id, ReferralRequest request);

}
