// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 3 (Polymorphism): an intern on a fixed stipend.
public class Intern extends Employee {
    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() { return "Intern"; }
}