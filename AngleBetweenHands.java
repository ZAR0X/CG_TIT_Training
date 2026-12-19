import java.util.Scanner;

public class AngleBetweenHands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String time = sc.nextLine();
        String[] timeArray = time.split(":");
        int hour = Integer.parseInt(timeArray[0]);
        int minute = Integer.parseInt(timeArray[1]);

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double difference = Math.abs(hourAngle - minuteAngle);

        if (difference > 180) {
            difference = difference - 180;
        }

        System.out.println("Smaller Hand Angle at " + time + " " + difference);

        sc.close();
    }
}