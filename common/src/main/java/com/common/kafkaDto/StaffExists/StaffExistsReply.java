package com.common.kafkaDto.StaffExists;

import java.util.UUID;

public record StaffExistsReply(UUID staffId, boolean exists) {}
