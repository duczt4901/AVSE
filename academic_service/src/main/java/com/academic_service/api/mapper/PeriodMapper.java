package com.academic_service.api.mapper;

import com.academic_service.api.dto.Period.PeriodReq;
import com.academic_service.api.dto.Period.PeriodRes;
import com.academic_service.api.dto.Period.PeriodUpdateReq;
import com.academic_service.domain.entity.Period;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

    @Mapper(componentModel = "spring")
    public interface PeriodMapper extends BaseMapper {

        @Mapping(target = "id", qualifiedByName = "baseResolveId")
        @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
        Period toModel(PeriodReq req);

        PeriodRes toRes(Period entity);

        @Mapping(target = "id", ignore = true)
        @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
        void update(@MappingTarget Period entity, PeriodUpdateReq req);
    }
