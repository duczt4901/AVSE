package com.student_service.api.kafka;

import com.common.kafkaDto.StaffExists.StaffExistsReply;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StaffExistsReplyListener {

    private final StaffExistsClient staffExistsClient;

    @KafkaListener(topics = "staff.exists.reply", groupId = "student-service-replies")
    public void onReply(StaffExistsReply reply) {
        staffExistsClient.complete(reply.staffId(), reply.exists());
    }
}