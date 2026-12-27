package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.LetterHistoryRequest;
import com.mftplus.correspondence.dto.response.LetterHistoryResponse;
import com.mftplus.correspondence.model.LetterHistory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface LetterHistoryMapper extends BaseMapper<LetterHistory, LetterHistoryRequest, LetterHistoryResponse> {
    @Override
    @Mapping(target = "letterId", source = "letter.id")
    LetterHistory toEntity(LetterHistoryRequest request);

    @Override
    LetterHistoryResponse toResponse(LetterHistory entity);
}
