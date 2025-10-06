package org.example.controller;

import org.example.factory.ContentFactory;
import org.example.factory.FactoryProducer;
import org.example.model.Appointment;

public class AppointmentController {
    public void createAppointment(String type) {
        ContentFactory factory = FactoryProducer.getFactory("appointment");
        Appointment appointment = (Appointment) factory.createContent(type);
        System.out.println("Tạo lịch hẹn thành công: " + appointment);
    }
}
