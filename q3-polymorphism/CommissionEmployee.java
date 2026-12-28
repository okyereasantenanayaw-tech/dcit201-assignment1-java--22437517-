// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 3 (Polymorphism): base salary plus commission on sales.
public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate; // a fraction: 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() { return salesTotal; }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() { return "Commission"; }
}