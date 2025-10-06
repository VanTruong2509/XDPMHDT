package org.example.factory;

import org.example.model.Survey;

public class SurveyFactory implements ContentFactory {
    @Override
    public Survey createContent(String type) {
        switch (type.toLowerCase()) {
            case "assist":
                return new Survey("ASSIST", "Đánh giá nguy cơ sử dụng ma túy.");
            case "crafft":
                return new Survey("CRAFFT", "Khảo sát nguy cơ nghiện ở thanh thiếu niên.");
            default:
                throw new IllegalArgumentException("Không tồn tại loại khảo sát: " + type);
        }
    }
}
