import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        
        if (a==0) {
            System.out.println("Not a quadratic equation");
            sc.close();
            return;
        }

        double root1, root2;
        String nature;

        double discriminant = b * b -4 * a * c;
         if (discriminant > 0) {
            root1 = (-b + Math.sqrt(discriminant))/(2*a);
            root2 = (-b - Math.sqrt(discriminant))/(2*a);
            nature = "Two Real Roots";

         } else if (discriminant < 0) {
            double realPart = -b/(2*a);
            double imaginaryPart = Math.sqrt(-discriminant)/(2*a);
            root1 = realPart + imaginaryPart;
            root2 = root1;
            nature = "No Real Root";
            
         } else  {
            root1 = -b/(2*a);
            root2 = root1;
            nature = "One Real Root";
         }

        System.out.println("Discriminant: " + discriminant + " | Nature: " + nature);
        System.out.println("Root 1: " + root1 + " | Root 2: " + root2);
        sc.close();
    }
}
