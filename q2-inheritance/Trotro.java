// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 2 (Inheritance): a trotro with a route and its own rate.
public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}