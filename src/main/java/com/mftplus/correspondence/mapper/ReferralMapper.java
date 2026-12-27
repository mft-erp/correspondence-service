package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.ReferralRequest;
import com.mftplus.correspondence.dto.response.ReferralResponse;
import com.mftplus.correspondence.model.Referral;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface ReferralMapper extends BaseMapper<Referral, ReferralRequest, ReferralResponse>{

    @Override
    Referral toEntity(ReferralRequest request);

    @Override
    ReferralResponse toResponse(Referral entity);

}
