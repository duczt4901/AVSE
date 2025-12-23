package com.staff_service.api.dto.Staff;

import java.util.UUID;

public record IdentityRes (
    UUID id,
    String fullName,
    String englishName
) { }
