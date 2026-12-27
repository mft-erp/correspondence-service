package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.AttachmentRequest;
import com.mftplus.correspondence.dto.response.AttachmentResponse;
import com.mftplus.correspondence.model.Attachment;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface AttachmentMapper extends BaseMapper<Attachment, AttachmentRequest, AttachmentResponse> {
    @Override
    @Mapping(target = "letter", ignore = true)//TODO: ??
    @BeanMapping(ignoreUnmappedSourceProperties = "letterId")//TODO: ??
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    Attachment toEntity(AttachmentRequest request);

    @Override
    @BeanMapping(ignoreUnmappedSourceProperties = {"id", "createdAt", "updatedAt", "deletedAt", "deleted", "version"
    , "letter"})//TODO: ??
    AttachmentResponse toResponse(Attachment entity);
}
