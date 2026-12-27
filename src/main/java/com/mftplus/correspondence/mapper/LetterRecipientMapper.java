package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.LetterRecipientRequest;
import com.mftplus.correspondence.dto.response.LetterRecipientResponce;
import com.mftplus.correspondence.model.LetterRecipient;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface LetterRecipientMapper extends BaseMapper<LetterRecipient, LetterRecipientRequest, LetterRecipientResponce>{

    @Override
    LetterRecipient toEntity(LetterRecipientRequest request);

    @Override
    LetterRecipientResponce toResponse(LetterRecipient entity);
}
