package com.example.messaging.consumer.listener;

import com.example.messaging.consumer.config.RabbitConfig;
import com.example.messaging.shared.MeetingEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MeetingEventListener {
    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void handleMeetingEvent(MeetingEvent event) {
        System.out.println("\n[NOTIFICATION] Meeting event received:");
        System.out.println("  Type: " + event.getType());
        System.out.println("  Id: " + event.getId());
        System.out.println("  Purpose: " + event.getPurpose());
        System.out.println("  Start: " + event.getStartTime());
        System.out.println("  End: " + event.getEndTime());
        System.out.println("  CreatedAt: " + event.getCreatedAt());
    }
}
