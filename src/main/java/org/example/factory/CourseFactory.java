package org.example.factory;

import org.example.model.Course;

public class CourseFactory implements ContentFactory {
    @Override
    public Course createContent(String type) {
        switch (type.toLowerCase()) {
            case "student":
                return new Course("Khóa học cho học sinh", "Nhận thức và kỹ năng phòng tránh ma túy.");
            case "parent":
                return new Course("Khóa học cho phụ huynh", "Nhận biết dấu hiệu sử dụng ma túy ở con cái.");
            case "teacher":
                return new Course("Khóa học cho giáo viên", "Hướng dẫn phòng chống ma túy trong trường học.");
            default:
                throw new IllegalArgumentException("Không tồn tại loại khóa học: " + type);
        }
    }
}
