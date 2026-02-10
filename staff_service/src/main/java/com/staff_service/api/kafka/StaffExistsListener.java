package com.staff_service.api.kafka;

import com.common.kafkaDto.StaffExists.StaffExistsReply;
import com.common.kafkaDto.StaffExists.StaffExistsRequest;
import com.staff_service.domain.repository.StaffRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StaffExistsListener {

    private final StaffRepo staffRepo;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "staff.exists.request", groupId = "staff-service")
    public void onRequest(StaffExistsRequest req) {
        boolean exists = staffRepo.existsById(req.staffId());
        kafkaTemplate.send("staff.exists.reply", req.staffId().toString(), new StaffExistsReply(req.staffId(), exists));
    }
}

