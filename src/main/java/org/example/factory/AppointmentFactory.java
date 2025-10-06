package org.example.factory;

import org.example.model.Appointment;

import java.time.LocalDateTime;

public class AppointmentFactory implements ContentFactory {
    @Override
    public Appointment createContent(String type) {
        switch (type.toLowerCase()) {
            case "consulting":
                return new Appointment("Tư vấn cá nhân", LocalDateTime.now().plusDays(1));
            case "training":
                return new Appointment("Hướng dẫn kỹ năng phòng tránh", LocalDateTime.now().plusDays(3));
            default:
                throw new IllegalArgumentException("Không tồn tại loại cuộc hẹn: " + type);
        }
    }
}
