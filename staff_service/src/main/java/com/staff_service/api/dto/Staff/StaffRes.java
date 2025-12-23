package com.staff_service.api.dto.Staff;

import java.time.LocalDate;
import java.util.UUID;

public record StaffRes (
         UUID id,
         String fullName,
         String englishName,
         Boolean gender,
         LocalDate birthday,
         String statusCode,
         String note
) {}
