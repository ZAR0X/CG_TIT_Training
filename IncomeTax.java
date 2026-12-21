import java.util.Scanner;

public class IncomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        // double income = 1400000;

        double tax = 0.0;

        if (income <= 300000) {
            tax = 0.0;
        } else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        } else if (income <= 1200000) {
            tax = (400000 * 0.05) + (income - 700000) *0.10;
        } else {
            tax = (400000 * 0.05) + (500000 * 0.10) + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax =  tax + cess;
        double takeHome = income - totalTax;

        System.out.println("Base tax: Rs " + tax);
        System.out.println("Cess: Rs " + cess);
        System.out.println("Total Tax: Rs " + totalTax);
        System.out.println("Net Take-Home  : Rs " + takeHome);
        sc.close();
    }
}
