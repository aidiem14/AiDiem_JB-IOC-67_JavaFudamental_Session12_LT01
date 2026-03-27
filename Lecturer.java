package LT01;

public class Lecturer extends Staff {
    private int teachingHours;

    public Lecturer(String id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public void setTeachingHours(int teachingHours) { this.teachingHours = teachingHours; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000); // 200.000 VNĐ/giờ
    }

    @Override
    public void checkPerformance() {
        if (teachingHours > 40) System.out.println("Đánh giá: Giảng viên xuất sắc.");
        else System.out.println("Đánh giá: Giảng viên đạt yêu cầu.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("   -> [Giảng viên] Số giờ dạy: %d | Tổng lương: %,.0f VND\n",
                teachingHours, calculateTotalSalary());
    }
}
