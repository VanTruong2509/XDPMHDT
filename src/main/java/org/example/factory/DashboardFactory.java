package org.example.factory;

import org.example.model.Dashboard;

public class DashboardFactory implements ContentFactory {
    @Override
    public Dashboard createContent(String type) {
        switch (type.toLowerCase()) {
            case "userreport":
                return new Dashboard("Báo cáo người dùng", "Thống kê số lượng người dùng, khóa học và khảo sát.");
            case "coursereport":
                return new Dashboard("Báo cáo khóa học", "Tổng hợp tỉ lệ hoàn thành và đánh giá các khóa học.");
            case "surveyreport":
                return new Dashboard("Báo cáo khảo sát", "Phân tích kết quả khảo sát nguy cơ sử dụng ma túy.");
            default:
                throw new IllegalArgumentException("Không tồn tại loại báo cáo: " + type);
        }
    }
}
