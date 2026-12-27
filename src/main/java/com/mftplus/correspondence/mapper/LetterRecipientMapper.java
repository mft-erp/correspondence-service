package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.LetterRecipientRequest;
import com.mftplus.correspondence.dto.response.LetterRecipientResponse;
import com.mftplus.correspondence.model.LetterRecipient;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface LetterRecipientMapper extends BaseMapper<LetterRecipient, LetterRecipientRequest, LetterRecipientResponse>{

    @Override
    LetterRecipient toEntity(LetterRecipientRequest request);

    @Override
    LetterRecipientResponse toResponse(LetterRecipient entity);
}
