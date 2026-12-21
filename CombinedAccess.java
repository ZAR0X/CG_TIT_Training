import java.util.Scanner;

public class CombinedAccess {

    public static int getBit(int number, int pos) {
        return (number >> pos) & 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the permission code: ");
        int permission = sc.nextInt();
        if (permission<0 || permission>7) {
            System.out.println("Invalid permission code");
        }
        
        String viewPerm = getBit(permission, 0) == 1 ? "Yes" : "No";
        String editPerm = getBit(permission, 1) == 1 ? "Yes" : "No";
        String deletePerm = getBit(permission, 2) == 1 ? "Yes" : "No";

        System.out.println("Code " + permission + "-> View: " + viewPerm + ", Edit: " + editPerm + ", Delete: " + deletePerm);
        sc.close();
    }
}
