package com.common.error;

import java.util.Map;

public class UpstreamUnavailableException extends DomainException {
    public UpstreamUnavailableException(String service) {
        super(ErrorCode.UPSTREAM_UNAVAILABLE, Map.of(
                "service", service
        ));
    }
}
