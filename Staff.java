package LT01;

public abstract class Staff implements ICapability {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Staff(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public abstract double calculateTotalSalary();

    // Getter và Setter cơ bản
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    // Phương thức in thông tin chung
    public void displayInfo() {
        System.out.printf("ID: %-5s | Tên: %-15s | Lương cơ bản: %,.0f VND\n", id, name, baseSalary);
    }
}