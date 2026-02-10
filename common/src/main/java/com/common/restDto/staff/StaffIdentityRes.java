package com.common.restDto.staff;

import java.util.UUID;

public record StaffIdentityRes (
        UUID id,
        String fullName,
        String englishName
) { }
