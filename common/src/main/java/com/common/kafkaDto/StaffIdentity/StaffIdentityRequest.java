package com.common.kafkaDto.StaffIdentity;

import java.util.UUID;

public record StaffIdentityRequest(
    UUID correlationId,
    UUID staffId
) {}
