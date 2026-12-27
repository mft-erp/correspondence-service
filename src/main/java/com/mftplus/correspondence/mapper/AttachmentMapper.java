package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.dto.request.AttachmentRequest;
import com.mftplus.correspondence.dto.response.AttachmentResponse;
import com.mftplus.correspondence.model.Attachment;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface AttachmentMapper extends BaseMapper<Attachment, AttachmentRequest, AttachmentResponse> {
    @Override
    //@Mapping(target = "letter", source = "letterId")
    Attachment toEntity(AttachmentRequest request);

    @Override
    AttachmentResponse toResponse(Attachment entity);
}
