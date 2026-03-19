package com.attendance_service.api.dto.Event;

import java.time.LocalDate;

public record EventRes (
     Integer id,
     LocalDate startDate,
     LocalDate endDate,
     Integer startPeriod,
     Integer endPeriod,
     Boolean isAnnually,
     String note
 ){}
