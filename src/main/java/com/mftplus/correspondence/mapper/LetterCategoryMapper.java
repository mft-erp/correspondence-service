package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.LetterCategoryRequest;
import com.mftplus.correspondence.dto.response.LetterCategoryResponse;
import com.mftplus.correspondence.model.LetterCategory;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface LetterCategoryMapper extends BaseMapper<LetterCategory, LetterCategoryRequest, LetterCategoryResponse> {
    @Override
    @Mapping(target = "letters", ignore = true)//TODO: ??
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    LetterCategory toEntity(LetterCategoryRequest request);

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {"id", "createdAt", "updatedAt", "deletedAt", "deleted", "version"
    , "letters"})//TODO: ??
    LetterCategoryResponse toResponse(LetterCategory entity);
}
