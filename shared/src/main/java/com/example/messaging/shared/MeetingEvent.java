package com.example.messaging.shared;

import java.time.Instant;

public class MeetingEvent {
    private String id;
    private String purpose;
    private Instant startTime;
    private Instant endTime;
    private EventType type;
    private Instant createdAt;

    public MeetingEvent() {
    }

    public MeetingEvent(String id, String purpose, Instant startTime, Instant endTime, EventType type, Instant createdAt) {
        this.id = id;
        this.purpose = purpose;
        this.startTime = startTime;
        this.endTime = endTime;
        this.type = type;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public void setStartTime(Instant startTime) {
        this.startTime = startTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public void setEndTime(Instant endTime) {
        this.endTime = endTime;
    }

    public EventType getType() {
        return type;
    }

    public void setType(EventType type) {
        this.type = type;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
