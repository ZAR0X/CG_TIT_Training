import java.util.Scanner;

public class ThreeFactorLoan {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Credit Score: ");
        int creditScore = sc.nextInt();

        if (creditScore<0 || creditScore>900) {
            System.out.println("Invalid credit score");
            sc.close();
            return;
        }

        System.out.println("Annual Income: ");
        int income = sc.nextInt();

        System.out.println("Debt Ratio: ");
        int debtRatio = sc.nextInt();

        if (debtRatio<0 || debtRatio>100) {
            System.out.println("Invalid debt ratio");
            sc.close();
            return;
        }

        String decision;

        if (creditScore<600) {
            decision = "Rejected";
        }
        else if (creditScore>=750 && debtRatio<=40) {
            decision = "Approved (Prime 9.0%)";
        }
        else if (creditScore<750 && debtRatio<=35 && income>=400000) {
            decision = "Approved (Standard 11.5%)";
        }
        else {
            decision = "Manual Review";
        }
        
        System.out.println("Loan Decision: " + decision);

        sc.close();
    }
}
