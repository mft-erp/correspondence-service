package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.LetterHistoryRequest;
import com.mftplus.correspondence.dto.response.LetterHistoryResponse;
import com.mftplus.correspondence.model.LetterHistory;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface LetterHistoryMapper extends BaseMapper<LetterHistory, LetterHistoryRequest, LetterHistoryResponse> {
    @Override
    @Mapping(target = "letter", ignore = true)//TODO: ??
    @BeanMapping(ignoreUnmappedSourceProperties = "letterId")//TODO: ??
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    LetterHistory toEntity(LetterHistoryRequest request);

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {"id", "createdAt", "updatedAt", "deletedAt", "deleted", "version"
    , "letter"})//TODO: ??
    LetterHistoryResponse toResponse(LetterHistory entity);
}
