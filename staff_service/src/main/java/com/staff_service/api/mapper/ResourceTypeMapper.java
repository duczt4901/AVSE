package com.staff_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.staff_service.api.dto.ResourceType.*;
import com.staff_service.domain.entity.ResourceType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ResourceTypeMapper extends BaseMapper {

    @Mapping(target = "id",             qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "active",         qualifiedByName = "baseResolveDefaultTrue")
    @Mapping(target = "permissionBindings", ignore = true)
    ResourceType toModel(ResourceTypeReq req);

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "active",         qualifiedByName = "baseResolveDefaultTrue")
    @Mapping(target = "permissionBindings", ignore = true)
    void update(@MappingTarget ResourceType e, ResourceTypeUpdateReq req);

    ResourceTypeDetailedRes toDetailed (ResourceType e);

    @Named("resourceTypeToRes")
    ResourceTypeRes toRes (ResourceType e);

}
