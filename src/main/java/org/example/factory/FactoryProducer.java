package org.example.factory;

public class FactoryProducer {
    public static ContentFactory getFactory(String choice) {
        switch (choice.toLowerCase()) {
            case "course":
                return new CourseFactory();
            case "survey":
                return new SurveyFactory();
            case "appointment":
                return new AppointmentFactory();
            case "media":
                return new MediaProgramFactory();
            case "dashboard":
                return new DashboardFactory();
            default:
                throw new IllegalArgumentException("Không tồn tại factory loại: " + choice);
        }
    }
}
