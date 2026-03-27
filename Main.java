package LT01;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Staff> staffList = new ArrayList<>();

    public static void main(String[] args) {
        int choice = 0;
        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ NHÂN SỰ =====");
            System.out.println("1. Thêm mới nhân sự");
            System.out.println("2. Hiển thị danh sách và tính lương");
            System.out.println("3. Cập nhật thông tin theo ID");
            System.out.println("4. Xóa nhân viên theo ID");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            choice = getIntInput(); // Hàm tùy chỉnh để chống lỗi nhập liệu

            switch (choice) {
                case 1:
                    addStaff();
                    break;
                case 2:
                    displayStaff();
                    break;
                case 3:
                    updateStaff();
                    break;
                case 4:
                    deleteStaff();
                    break;
                case 5:
                    System.out.println("Đang thoát chương trình. Tạm biệt!");
                    return; // Kết thúc hàm main
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 5.");
            }
        }
    }

    private static void addStaff() {
        System.out.println("\nChọn loại nhân sự muốn thêm:");
        System.out.println("1. Giảng viên");
        System.out.println("2. Nhân viên hành chính");
        System.out.print("Lựa chọn: ");
        int type = getIntInput();

        if (type != 1 && type != 2) {
            System.out.println("Lựa chọn sai, quay lại menu chính.");
            return;
        }

        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();
        System.out.print("Nhập Tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập Lương cơ bản: ");
        double baseSalary = getDoubleInput();

        if (type == 1) {
            System.out.print("Nhập số giờ dạy: ");
            int hours = getIntInput();
            staffList.add(new Lecturer(id, name, baseSalary, hours));
            System.out.println("Thêm Giảng viên thành công!");
        } else {
            System.out.print("Nhập tiền thưởng: ");
            double bonus = getDoubleInput();
            staffList.add(new AdminStaff(id, name, baseSalary, bonus));
            System.out.println("Thêm Nhân viên hành chính thành công!");
        }
    }

    private static void displayStaff() {
        if (staffList.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("\n--- DANH SÁCH NHÂN SỰ ---");

        for (Staff staff : staffList) {
            staff.displayInfo();
            staff.checkPerformance();
            System.out.println("-".repeat(40));
        }
    }

    private static void updateStaff() {
        System.out.print("Nhập ID nhân viên cần cập nhật: ");
        String id = scanner.nextLine();

        for (Staff staff : staffList) {
            if (staff.getId().equalsIgnoreCase(id)) {
                System.out.print("Nhập Tên mới (Enter để giữ nguyên): ");
                String newName = scanner.nextLine();
                if (!newName.trim().isEmpty()) staff.setName(newName);

                System.out.print("Nhập Lương cơ bản mới: ");
                staff.setBaseSalary(getDoubleInput());

                // Kiểm tra loại nhân viên để cập nhật thuộc tính riêng
                if (staff instanceof Lecturer) {
                    System.out.print("Nhập số giờ dạy mới: ");
                    ((Lecturer) staff).setTeachingHours(getIntInput());
                } else if (staff instanceof AdminStaff) {
                    System.out.print("Nhập tiền thưởng mới: ");
                    ((AdminStaff) staff).setBonus(getDoubleInput());
                }
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy nhân viên với ID: " + id);
    }

    private static void deleteStaff() {
        System.out.print("Nhập ID nhân viên cần xóa: ");
        String id = scanner.nextLine();

        // Sử dụng removeIf của ArrayList (cách hiện đại trong Java)
        boolean removed = staffList.removeIf(staff -> staff.getId().equalsIgnoreCase(id));
        if (removed) {
            System.out.println("Đã xóa nhân viên thành công.");
        } else {
            System.out.println("Không tìm thấy nhân viên để xóa.");
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Lỗi định dạng! Vui lòng nhập số nguyên: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Lỗi định dạng! Vui lòng nhập số (ví dụ: 1000000): ");
            }
        }
    }
}
