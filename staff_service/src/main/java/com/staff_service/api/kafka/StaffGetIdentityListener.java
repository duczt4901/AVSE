package com.staff_service.api.kafka;

import com.common.kafkaDto.StaffIdentity.StaffIdentityReply;
import com.common.kafkaDto.StaffIdentity.StaffIdentityRequest;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.domain.repository.StaffRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StaffGetIdentityListener {

    private final StaffRepo staffRepo;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "staff.get-identity.request", groupId = "staff-service")
    public void onRequest(StaffIdentityRequest req){
        IdentityRes staffOpt = staffRepo.getThisStaffIdentity(req.staffId());

        StaffIdentityReply reply = new StaffIdentityReply(
                req.correlationId(),
                staffOpt.id() != null,
                staffOpt.id(),
                staffOpt.fullName(),
                staffOpt.englishName());

        kafkaTemplate.send("staff.get-identity.reply", req.correlationId().toString(), reply);
    }
}
