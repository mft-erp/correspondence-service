package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.LetterRequest;
import com.mftplus.correspondence.dto.response.LetterResponse;
import com.mftplus.correspondence.model.Letter;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface LetterMapper extends BaseMapper<Letter, LetterRequest, LetterResponse>{

    @Override
    Letter toEntity(LetterRequest request);

    @Override
    LetterResponse toResponse(Letter entity);
}
