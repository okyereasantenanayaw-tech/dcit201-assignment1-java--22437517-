// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 3 (Polymorphism): tests pay, roles, bonuses, totals and descriptions.
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Akosua Owusu", "S001", 4000),
                new HourlyEmployee("Yaw Darko", "H002", 20, 170),
                new CommissionEmployee("Efua Asante", "C003", 2000, 30000, 0.05),
                new Intern("Kwame Addo", "I004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("--- Bonuses for " + staff[0].getName() + " (" + staff[0].getStaffId() + ") ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("--- Overtime boundary at GHS 20 per hour ---");
        for (double hours : new double[] {150, 160, 161}) {
            Employee e = new HourlyEmployee("Test", "T000", 20, hours);
            System.out.printf("%.0f hours: GHS %.2f%n", hours, e.calculatePay());
        }
    }
}