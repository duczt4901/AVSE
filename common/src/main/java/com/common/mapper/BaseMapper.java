package com.common.mapper;

import org.mapstruct.Named;

public interface BaseMapper {

    @Named("baseResolveId")
    default String resolveId(String id) {
        return MappingResolver.resolveId(id);
    }

    @Named("baseResolveEmail")
    default String resolveEmail(String email) {
        return MappingResolver.resolveEmail(email);
    }

    @Named("baseResolvePhone")
    default String resolvePhone(String phone) {
        return MappingResolver.resolvePhoneNumber(phone);
    }

    @Named("baseResolveText")
    default String resolveText(String s) {
        return MappingResolver.resolveText(s);
    }

    @Named("baseResolveDefaultTrue")
    default Boolean resolveDefaultTrue(Boolean input) {
        return MappingResolver.resolveDefaultTrue(input);
    }

    @Named("baseResolveDefaultFalse")
    default Boolean resolveDefaultFalse(Boolean input) {
        return MappingResolver.resolveDefaultFalse(input);
    }
}