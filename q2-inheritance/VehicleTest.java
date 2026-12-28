// Name: Agyekum Ohene Daniel | Student ID: 22443951 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-24", 5, 5.00),
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GW-5678-23", 8.00, true),
            new IntercityBus("AS-2222-22", 50, 20.00, "STC"),
            new VipBus("GT-9999-25", 40, 20.00, "VIP Transport", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
