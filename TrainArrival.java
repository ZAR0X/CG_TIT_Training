import java.util.Scanner;

public class TrainArrival {

    static String arrivalTime(int hours, int minutes, int duration) {
        int totalMinutes = hours * 60 + minutes;
        int arrivalMinutes = (totalMinutes + duration) % 1440;
        int arrivalHour = arrivalMinutes / 60;
        int arrivalMinute = arrivalMinutes % 60;

        String dayString = "";
        if (totalMinutes + duration >= 1440) {
            int days = (totalMinutes + duration) / 1440;
            dayString = " (+" + days + " days)";
        }

        return arrivalHour + ":" + arrivalMinute + dayString;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Departure Time (HH:MM): ");
        String depTime = sc.nextLine();
        int hours = Integer.parseInt(depTime.split(":")[0]);
        int minutes = Integer.parseInt(depTime.split(":")[1]);

        if (hours<0 || hours>24 || minutes<0 || minutes>60) {
            System.out.println("Invalid Time");
            sc.close();
            return;
        }

        System.out.println("Enter Total Duration (in minutes): ");
        int duration = sc.nextInt();

        String arrivaltimeString = arrivalTime(hours, minutes, duration);

        System.out.println("Arrival Time: " + arrivaltimeString);
        sc.close();

    }
}
