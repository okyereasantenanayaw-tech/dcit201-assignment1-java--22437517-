// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 3 (Polymorphism): payroll operations that work on any Employee.
import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // percent is a whole percentage: 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format(Locale.US, "%s worked %.1f hours", h.getName(), h.getHoursWorked());
        }
        if (e instanceof CommissionEmployee c) {
            return String.format(Locale.US, "%s sold GHS %.2f", c.getName(), c.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount";
    }
}