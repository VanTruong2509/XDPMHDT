package org.example.factory;

import org.example.model.MediaProgram;

public class MediaProgramFactory implements ContentFactory {
    @Override
    public MediaProgram createContent(String type) {
        switch (type.toLowerCase()) {
            case "school":
                return new MediaProgram("Chương trình học đường", "Học sinh, sinh viên", "Nâng cao nhận thức về tác hại ma túy");
            case "community":
                return new MediaProgram("Chương trình cộng đồng", "Người dân địa phương", "Tuyên truyền phòng chống ma túy trong xã hội");
            case "online":
                return new MediaProgram("Chiến dịch online", "Mọi đối tượng", "Lan tỏa thông điệp qua mạng xã hội");
            default:
                throw new IllegalArgumentException("Không tồn tại chương trình: " + type);
        }
    }
}
