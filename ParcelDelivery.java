import java.util.Scanner;

public class ParcelDelivery {

    static String getTiers(int priorityScore) {
        String tier;
        if (priorityScore>=80) {
            tier = "1 Urgent";
        } else if (priorityScore>=40) {
            tier = "2 Fast";
        }
        else {
            tier = "3 Standard";
        }
        return tier;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Fragile (Y/N): ");
        boolean fragile = sc.nextLine().toUpperCase().charAt(0)=='Y';
        System.out.println("Perishable (Y/N): ");
        boolean perishable = sc.nextLine().toUpperCase().charAt(0)=='Y';
        System.out.println("Express Delivery (Y/N): ");
        boolean expressDelivery = sc.nextLine().toUpperCase().charAt(0)=='Y';
        System.out.println("Distance in km: ");
        int distance = sc.nextInt();
        
        int priorityScore = 0;

        if (fragile) {
            priorityScore += 40;
        }
        if (perishable) {
            priorityScore += 50;
        }
        if (expressDelivery) {
            priorityScore += 30;
        }
        if (distance>200) {
            priorityScore += 20;
        }
        
        String tier = ParcelDelivery.getTiers(priorityScore);
        System.out.println("Priority Score: " + priorityScore + " | Tier: Tier-" + tier); 
        sc.close();

    }
}
