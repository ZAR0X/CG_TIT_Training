import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Room Type (S,  D, U): ");
        char roomType = Character.toUpperCase(sc.next().charAt(0));

        if (roomType != 'S' && roomType != 'D' && roomType != 'U') {
            System.out.println("Invalid room type.");
            sc.close();
            return;
        }

        System.out.println("Enter Number of Nights: ");
        int night = sc.nextInt();

        System.out.println("If Peak Season: ");
        char peakSeason = Character.toUpperCase(sc.next().charAt(0));

        if (peakSeason != 'Y' && peakSeason != 'N') {
            System.out.println("Invalid input for peak season.");
            sc.close();
            return;
        }

        System.out.println("If Weekend: ");
        char weekend = Character.toUpperCase(sc.next().charAt(0));

        if (weekend != 'Y' && weekend != 'N') {
            System.out.println("Invalid input for weekend.");
            sc.close();
            return;
        }

        System.out.println("If Breakfast: ");
        char breakfast = Character.toUpperCase(sc.next().charAt(0));

        if (breakfast != 'Y' && breakfast != 'N') {
            System.out.println("Invalid input for breakfast.");
            sc.close();
            return;
        }

        double tariff = 0;

        switch (roomType) {
            case 'S':
                tariff = 2500;
                break;
            case 'D':
                tariff = 4000;
                break;
            case 'U':
                tariff = 7000;
                break;
        }

        if (peakSeason == 'Y') {
            tariff *= 1.25;
        }

        if (weekend == 'Y') {
            tariff += 500;
        }

        if (breakfast == 'Y') {
            tariff += 350;
        }
        System.out.println("Nightly Rate: " + tariff);
        System.out.println(night + "-Night Total: " + tariff * night);
        sc.close();
    }
}
