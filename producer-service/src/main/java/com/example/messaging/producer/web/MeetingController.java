package com.example.messaging.producer.web;

import com.example.messaging.producer.config.RabbitConfig;
import com.example.messaging.shared.EventType;
import com.example.messaging.shared.MeetingEvent;
import java.time.Instant;
import java.util.UUID;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/meetings")
public class MeetingController {
    private final RabbitTemplate rabbitTemplate;

    public MeetingController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping
    public MeetingEvent createMeeting(@RequestBody MeetingRequest request) {
        MeetingEvent event = new MeetingEvent(
            UUID.randomUUID().toString(),
            request.getPurpose(),
            request.getStartTime(),
            request.getEndTime(),
            EventType.CREATED,
            Instant.now()
        );
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY, event);
        return event;
    }

    @PutMapping("/{id}")
    public MeetingEvent updateMeeting(@PathVariable String id, @RequestBody MeetingRequest request) {
        MeetingEvent event = new MeetingEvent(
            id,
            request.getPurpose(),
            request.getStartTime(),
            request.getEndTime(),
            EventType.UPDATED,
            Instant.now()
        );
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY, event);
        return event;
    }
}
