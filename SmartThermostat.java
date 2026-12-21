import java.util.Scanner;

public class SmartThermostat {

    public enum Season {
        SUMMER("Summer"),
        WINTER("Winter");

        String season;
        Season(String season) {
            this.season = season;
        }

        @Override
        public String toString() {
            return season;
        }
    }
    
    public static String getMode(Season season, int temprature) {
        String mode;
        switch (season) {
            case SUMMER:
                if (temprature>28) {
                    mode = "High Cool";
                }
                else if (temprature>22) {
                    mode = "Eco cool";
                }
                else {
                    mode = "Fan Only";
                }
                
                break;
            case WINTER:
                if (temprature<16) {
                    mode = "High Heat";
                }
                else if (temprature<23) {
                    mode = "Eco Heat";
                }
                else {
                    mode = "Fan Only";
                }
                
                break;
            default:
                mode = "Invalid Season";
        }
        return mode;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the season (Summer/Winter): ");
        Season season = Season.valueOf(sc.next().toUpperCase());

        System.out.println("Enter the Room Temprature: ");
        int temprature = sc.nextInt();

        String mode = getMode(season, temprature);
        System.out.println("Season:"+ season.toString() + " | Temp: " + temprature + "C -> Mode:" + mode);
        sc.close();
    }
}
