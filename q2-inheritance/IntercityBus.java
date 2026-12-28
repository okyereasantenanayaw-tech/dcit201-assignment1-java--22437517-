// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 2 (Inheritance): an intercity bus run by a company; uses the normal fare.
public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() { return company; }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}