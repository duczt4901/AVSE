package com.student_service.api.kafka;

import com.common.kafkaDto.StaffIdentity.StaffIdentityReply;
import com.common.kafkaDto.StaffIdentity.StaffIdentityRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Component
@RequiredArgsConstructor
public class StaffGetIdentityClient {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ConcurrentHashMap<String, CompletableFuture<StaffIdentityReply>> pending = new ConcurrentHashMap<>();

    public StaffIdentityReply getIdentity(UUID id, Duration timeout) {
        UUID correlationId = UUID.randomUUID();

        CompletableFuture<StaffIdentityReply> future = new CompletableFuture<>();
        pending.put(correlationId.toString(), future);

        kafkaTemplate.send("staff.get-identity.request", correlationId.toString(), new StaffIdentityRequest(correlationId, id));
        try {
            return future.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            throw new RuntimeException("Timeout staff.get-identity staffId=" + id, e);
        } catch (Exception e) {
            throw new RuntimeException("Failed staff.get-identity staffId=" + id, e);
        } finally {
            pending.remove(correlationId.toString());
        }
    }

    public void complete(StaffIdentityReply reply) {
        CompletableFuture<StaffIdentityReply> future = pending.get(reply.correlationId().toString());
        if (future != null) future.complete(reply);
    }
}
