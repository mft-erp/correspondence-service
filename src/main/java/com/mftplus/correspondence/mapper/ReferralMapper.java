package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.ReferralRequest;
import com.mftplus.correspondence.dto.response.ReferralResponce;
import com.mftplus.correspondence.model.Referral;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface ReferralMapper extends BaseMapper<Referral, ReferralRequest, ReferralResponce>{

    @Override
    Referral toEntity(ReferralRequest request);

    @Override
    ReferralResponce toResponse(Referral entity);

}
