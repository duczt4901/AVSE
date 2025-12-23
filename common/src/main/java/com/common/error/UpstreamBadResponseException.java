package com.common.error;

import java.util.Map;

public class UpstreamBadResponseException extends DomainException {
    public UpstreamBadResponseException(String service, int status) {
        super(ErrorCode.UPSTREAM_BAD_RESPONSE, Map.of(
                "service", service,
                "status", status
        ));
    }
}
