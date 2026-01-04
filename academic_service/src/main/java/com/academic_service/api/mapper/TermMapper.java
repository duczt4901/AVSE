package com.academic_service.api.mapper;

import com.academic_service.api.dto.Term.TermReq;
import com.academic_service.api.dto.Term.TermRes;
import com.academic_service.api.dto.Term.TermUpdateReq;
import com.academic_service.domain.entity.Term;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TermMapper extends BaseMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    @Mapping(target = "season", ignore = true)
    @Mapping(target = "academicYear", ignore = true)
    Term toModel(TermReq req);

    @Mapping(target = "seasonId", source = "season.id")
    @Mapping(target = "academicYearId", source = "academicYear.id")
    TermRes toRes(Term entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    @Mapping(target = "season", ignore = true)
    @Mapping(target = "academicYear", ignore = true)
    void update(@MappingTarget Term entity, TermUpdateReq req);
}
