package com.academic_service.api.mapper;

import com.academic_service.api.dto.Season.SeasonReq;
import com.academic_service.api.dto.Season.SeasonRes;
import com.academic_service.api.dto.Season.SeasonUpdateReq;
import com.academic_service.domain.entity.Season;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface SeasonMapper extends BaseMapper {

    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    @Mapping(target = "startDate", source = "startDate")
    @Mapping(target = "endDate", source = "endDate")
    @Mapping(target = "id", ignore = true)
    Season toModel(SeasonReq req);

    SeasonRes toRes(Season entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    @Mapping(target = "startDate", source = "startDate")
    @Mapping(target = "endDate", source = "endDate")
    void update(@MappingTarget Season entity, SeasonUpdateReq req);

    default LocalDate map(String value) {
        return value == null ? null : LocalDate.parse(value);
    }
}
