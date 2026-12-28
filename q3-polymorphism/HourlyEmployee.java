// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 3 (Polymorphism): paid by the hour, with 1.5x overtime after 160 hours.
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // no fixed monthly salary
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        double normalHours = Math.min(hoursWorked, 160);
        double extraHours = Math.max(hoursWorked - 160, 0);
        return normalHours * hourlyRate + extraHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() { return "Hourly"; }
}