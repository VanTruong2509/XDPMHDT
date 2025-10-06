package org.example.model;

import java.time.LocalDateTime;

public class Appointment {
    private String type;
    private LocalDateTime schedule;

    public Appointment(String type, LocalDateTime schedule) {
        this.type = type;
        this.schedule = schedule;
    }

    public String getType() {
        return type;
    }

    public LocalDateTime getSchedule() {
        return schedule;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "type='" + type + '\'' +
                ", schedule=" + schedule +
                '}';
    }
}
