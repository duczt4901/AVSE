package com.common.jpa;

import java.util.function.Function;

public record RelationUsage<ID>(
        String holderEntityName,               // "Nhân sự", "Lịch sử chấm công", ...
        Function<ID, Long> holderCountFetcher, // statusId -> staffRepo.countByStaffStatusId(statusId)
        String lookupPathTemplate              // "/staff?statusId=%s" (dùng String.format)
) { }
