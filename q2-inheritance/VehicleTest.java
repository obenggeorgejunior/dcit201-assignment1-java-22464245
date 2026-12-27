/*
 * Name: Obeng George Junior
 * Student ID: 22464245
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Legon"),
            new Taxi("GW-5678-24", 10.00, true),
            new IntercityBus("GT-9012-24", 50, 20.00, "STC"),
            new VipBus("GS-3456-24", 30, 30.00, "VIP Jeoun", true)
        };

        double distance = 20;

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for %.0f km: GHS %.2f%n",
                    distance, vehicle.calculateFare(distance));

            System.out.println("--------------------------------");
        }
    }
}