package com.common.kafkaDto.StaffIdentity;

import java.util.UUID;

public record StaffIdentityReply (
    UUID correlationId,
    boolean found,
    UUID staffId,
    String fullName,
    String englishName
) {}
