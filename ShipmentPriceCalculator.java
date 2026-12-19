import java.util.Scanner;

public class ShipmentPriceCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone;
        double weight;
        boolean hazardous;
        boolean priority;

        System.out.println("Enter the zone");
        zone = sc.next().charAt(0);

        System.out.println("Enter weight");
        weight = sc.nextDouble();

        System.out.println("Is Hazardous (Y or N) ?");
        char ans1 = sc.next().charAt(0);
        if (ans1 == 'Y') {
            hazardous = true;
        } else {
            hazardous = false;
        }

        System.out.println("Is Priority (Y or N) ?");
        char ans2 = sc.next().charAt(0);
        if (ans2 == 'Y') {
            priority = true;
        } else {
            priority = false;
        }

        double zoneBaseCharge = 0.0;
        double HeavyFee = 0.0;
        double hazardFee = 0.0;
        double Total = 0.0;

        if (zone == 'N') {
            zoneBaseCharge = weight * 12;
            Total = Total + zoneBaseCharge;
        } else if (zone == 'S') {
            zoneBaseCharge = weight * 15;
            Total = Total + zoneBaseCharge;
        } else if (zone == 'E') {
            zoneBaseCharge = weight * 18;
            Total = Total + zoneBaseCharge;
        } else {
            zoneBaseCharge = weight * 14;
            Total = Total + zoneBaseCharge;
        }

        if (weight > 50) {
            HeavyFee = zoneBaseCharge * 0.10;
            Total = Total + HeavyFee;
        }

        if (hazardous) {
            hazardFee = 500;
            Total = Total + hazardFee;
        }

        if (priority) {
            Total = Total * 1.25;
        }

        System.out.println("Zone Base Charge: " + zoneBaseCharge);
        System.out.println("Heavy Fee (10%): " + HeavyFee);
        System.out.println("Hazard Escort Fee: " + hazardFee);
        System.out.println("Priority Total: " + Total);

        sc.close();


    }
}