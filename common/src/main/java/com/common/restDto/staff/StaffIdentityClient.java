package com.common.restDto.staff;

import com.common.api.ApiResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class StaffIdentityClient {

    private final WebClient staffWebClient;

    @CircuitBreaker(name="staffIdentity", fallbackMethod="fallback")
    @TimeLimiter(name="staffIdentity")
    @Retry(name="staffIdentity")
    public CompletableFuture<Optional<StaffIdentityRes>> getIdentityAsync(UUID staffId) {
        return staffWebClient.get()
                .uri("/staff/identity/{id}", staffId)
                .exchangeToMono(resp -> {
                    if (resp.statusCode().is2xxSuccessful()) {
                        return resp.bodyToMono(new ParameterizedTypeReference<ApiResponse<StaffIdentityRes>>() {})
                                .map(ApiResponse::data);
                    }
                    if (resp.statusCode().value() == 404) {
                        return Mono.empty(); // không có data
                    }
                    return resp.createException().flatMap(Mono::error);
                })
                .map(Optional::ofNullable)
                .defaultIfEmpty(Optional.empty())
                .onErrorReturn(Optional.empty())
                .toFuture();
    }




//    @Cacheable(cacheNames="staffIdentity", key="#p0", unless="#result == null || #result.isEmpty()")
    public Optional<StaffIdentityRes> getIdentity(UUID staffId) {
        try {
            return getIdentityAsync(staffId).get();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    private CompletableFuture<Optional<StaffIdentityRes>> fallback(UUID staffId, Throwable ex) {
        return CompletableFuture.completedFuture(Optional.empty());
    }

}
