// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 2 (Inheritance): tests each vehicle type through a Vehicle[] array.
public class VehicleTest {
    private static void show(Vehicle v) {
        System.out.println(v.getClass().getSimpleName() + ": " + v.getDetails());
        System.out.printf("  Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
    }

    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Vehicle("GR-1234-24", 15, 5.00),
                new Trotro("GT-2345-23", 15, 3.00, "Madina - Circle"),
                new Taxi("GW-3456-22", 10.00, true),
                new IntercityBus("AS-4567-24", 50, 40.00, "STC"),
                new VipBus("GE-5678-25", 45, 40.00, "VIP Jeoun", true)
        };

        System.out.println("--- One of each type ---");
        for (Vehicle v : vehicles) {
            show(v);
        }

        System.out.println("--- The other yes/no cases ---");
        show(new Taxi("GW-7890-21", 10.00, false));
        show(new VipBus("GE-8901-22", 45, 40.00, "VIP Jeoun", false));

        System.out.println("--- Getters ---");
        System.out.println("Taxi registration: " + vehicles[2].getRegistrationNumber());
        System.out.println("Taxi capacity: " + vehicles[2].getCapacity());
        System.out.println("Bus company: " + ((IntercityBus) vehicles[3]).getCompany());
        System.out.println("Rate per km: " + Vehicle.RATE_PER_KM);
    }
}