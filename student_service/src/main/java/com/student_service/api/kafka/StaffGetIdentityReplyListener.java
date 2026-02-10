package com.student_service.api.kafka;

import com.common.kafkaDto.StaffIdentity.StaffIdentityReply;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StaffGetIdentityReplyListener {

    private final StaffGetIdentityClient staffGetIdentityClient;

    @KafkaListener(topics = "staff.get-identity.reply", groupId = "student-service-replies")
    public void onReply(StaffIdentityReply reply) {
        staffGetIdentityClient.complete(reply);
    }
}
