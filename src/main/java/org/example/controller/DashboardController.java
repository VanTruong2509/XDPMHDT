package org.example.controller;

import org.example.factory.ContentFactory;
import org.example.factory.FactoryProducer;
import org.example.model.Dashboard;

public class DashboardController {
    public void createReport(String type) {
        ContentFactory factory = FactoryProducer.getFactory("dashboard");
        Dashboard dashboard = (Dashboard) factory.createContent(type);
        System.out.println("Tạo báo cáo Dashboard: " + dashboard);
    }
}
