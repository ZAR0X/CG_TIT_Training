import java.util.Scanner;

public class WaterSupplyMeter {

    public static double calculateWaterBill(int usage){
        double bill;

        if (usage <= 20) {
            bill = 15*usage;
            if (usage<15) {
                bill -= 100;
            }
        } else if (usage <= 50) {
            bill = (20*15) + (usage-20)*28;
        } else {
            bill = (20*15) + (30*28) + (usage-50)*42;
        }
        
        return bill;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the water usage: ");
        int usage = sc.nextInt();
        double bill = calculateWaterBill(usage);
        double levy = 0;
        if (usage >= 60) {
            levy = bill*0.12;
        }
        System.out.println("Usage Charge: Rs " + bill + " | Levy (" + (levy>0?"12%":"0") + "): Rs " + levy + " | Total: Rs " + (bill + levy));
        sc.close();
    }
}    
