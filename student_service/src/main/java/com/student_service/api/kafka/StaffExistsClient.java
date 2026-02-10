package com.student_service.api.kafka;

import com.common.kafkaDto.StaffExists.StaffExistsRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.*;

@Component
@RequiredArgsConstructor
public class StaffExistsClient {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private final ConcurrentHashMap<String, CompletableFuture<Boolean>> pending = new ConcurrentHashMap<>();

    public boolean exists(UUID id, Duration timeout) {
        CompletableFuture<Boolean> future = new CompletableFuture<>();
        pending.put(id.toString(), future);

        kafkaTemplate.send("staff.exists.request", id.toString(), new StaffExistsRequest(id));

        try {
            return future.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            throw new RuntimeException("Timeout checking staffId=" + id);
        } catch (Exception e) {
            throw new RuntimeException("Failed checking staffId=" + id, e);
        } finally {
            pending.remove(id.toString());
        }
    }

    public void complete(UUID id, boolean exists) {
        CompletableFuture<Boolean> future = pending.get(id.toString());
        if (future != null) future.complete(exists);
    }
}
