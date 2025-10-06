package org.example;

import org.example.controller.*;
import org.example.model.User;
import org.example.utils.LoggerUtil;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthController authController = new AuthController();
        User currentUser = null;

        System.out.println("===== HỆ THỐNG PHÒNG NGỪA MA TÚY CỘNG ĐỒNG =====");
        System.out.print("Tên đăng nhập: ");
        String username = scanner.nextLine();
        System.out.print("Mật khẩu: ");
        String password = scanner.nextLine();

        currentUser = authController.login(username, password);
        if (currentUser == null) {
            System.out.println("Không thể đăng nhập. Thoát chương trình.");
            return;
        }

        HomeController home = new HomeController();
        CourseController course = new CourseController();
        SurveyController survey = new SurveyController();
        MediaController media = new MediaController();
        DashboardController dashboard = new DashboardController();
        AppointmentController appointment = new AppointmentController();

        int choice;
        do {
            System.out.println("\n===== MENU CHÍNH =====");
            System.out.println("1. Giới thiệu tổ chức");
            System.out.println("2. Tạo khóa học");
            System.out.println("3. Làm khảo sát");
            System.out.println("4. Tạo chương trình truyền thông");
            System.out.println("5. Tạo báo cáo Dashboard");
            System.out.println("6. Đặt lịch hẹn tư vấn");
            System.out.println("7. Đăng xuất");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> home.showHomePage();
                case 2 -> {
                    System.out.print("Loại người dùng (student/parent/teacher): ");
                    String t = scanner.nextLine();
                    course.createCourseForUser(t);
                    LoggerUtil.log(currentUser.getName() + " tạo khóa học loại: " + t);
                }
                case 3 -> {
                    System.out.print("Loại khảo sát (assist/crafft): ");
                    String s = scanner.nextLine();
                    survey.createSurvey(s);
                    LoggerUtil.log(currentUser.getName() + " làm khảo sát: " + s);
                }
                case 4 -> {
                    System.out.print("Loại chương trình (school/community/online): ");
                    String m = scanner.nextLine();
                    media.createMediaProgram(m);
                    LoggerUtil.log(currentUser.getName() + " tạo chương trình: " + m);
                }
                case 5 -> {
                    System.out.print("Loại báo cáo (userreport/coursereport/surveyreport): ");
                    String d = scanner.nextLine();
                    dashboard.createReport(d);
                    LoggerUtil.log(currentUser.getName() + " tạo báo cáo: " + d);
                }
                case 6 -> {
                    System.out.print("Loại lịch hẹn (consulting/training): ");
                    String a = scanner.nextLine();
                    appointment.createAppointment(a);
                    LoggerUtil.log(currentUser.getName() + " đặt lịch hẹn: " + a);
                }
                case 7 -> {
                    authController.logout(currentUser);
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (true);
    }
}
