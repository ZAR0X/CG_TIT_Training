import java.util.Scanner;

public class NextDate {


    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    
    public static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return -1; 
        }
    }


    public static String getNextDate(int day, int month, int year) {
        int maxDays = getDaysInMonth(month, year);

        if (month < 1 || month > 12 || day < 1 || day > maxDays) {
            return "Invalid Date";
        }


        day++;
        if (day > maxDays) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        
        return String.format("%02d-%02d-%04d", day, month, year);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Current Date (DD-MM-YYYY): ");
        String input = sc.nextLine().trim();
        
        String[] parts = input.split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        String nextDate = getNextDate(day, month, year);
        System.out.println("Next Date: " + nextDate);
        
        sc.close();
    }
}