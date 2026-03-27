package LT01;

public class AdminStaff extends Staff {
    private double bonus;

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        if (bonus > 1000000) System.out.println("Đánh giá: Nhân viên hoàn thành xuất sắc nhiệm vụ.");
        else System.out.println("Đánh giá: Nhân viên hoàn thành nhiệm vụ.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("   -> [Hành chính] Thưởng: %,.0f VND | Tổng lương: %,.0f VND\n",
                bonus, calculateTotalSalary());
    }
}
