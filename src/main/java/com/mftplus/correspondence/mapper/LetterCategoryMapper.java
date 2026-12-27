package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.LetterCategoryRequest;
import com.mftplus.correspondence.dto.response.LetterCategoryResponse;
import com.mftplus.correspondence.model.LetterCategory;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface LetterCategoryMapper extends BaseMapper<LetterCategory, LetterCategoryRequest, LetterCategoryResponse> {
    @Override
    LetterCategory toEntity(LetterCategoryRequest request);

    @Override
    LetterCategoryResponse toResponse(LetterCategory entity);
}
