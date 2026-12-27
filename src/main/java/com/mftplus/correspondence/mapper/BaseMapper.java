package com.mftplus.correspondence.mapper;

import com.mftplus.correspondence.model.BaseEntity;

import java.util.List;


public interface BaseMapper<E extends BaseEntity, Req, Res> {

    E toEntity(Req request);

    Res toResponse(E entity);

    List<E> toEntityList(List<Req> requestList);

    List<Res> toResponseList(List<E> entityList);

}
