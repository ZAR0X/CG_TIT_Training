import java.util.Scanner;

public class ExactChangeCoin {

    static int ticketPrice = 637;
    static int notes[] = {500, 200, 100, 50, 20, 10, 5, 2, 1};

    static int[] getChange(int amount) {
        int count[] = new int[9];
        for (int i = 0; i < notes.length; i++) {
            if (amount >= notes[i]) {
                count[i] = amount / notes[i];
                amount = amount % notes[i];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount paid: ");
        int amountPaid = sc.nextInt();

        if (amountPaid<637) {
            System.out.println("Please provide the exact amount or more");
            sc.close();
            return;
        }

        int change = amountPaid - ticketPrice;

        int count[] = getChange(change);
        System.out.println("Change Owed: Rs " + change);
        for (int i = 0; i<8; i++) {
            System.out.print(notes[i] + "x" + count[i] + " | ");
        }
        System.out.println(notes[8] + "x" + count[8]);
        sc.close();
    }
}