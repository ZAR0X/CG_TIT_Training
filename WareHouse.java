import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WareHouse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter zone coordinates:");
        // Example input: Zone 1: (2,3) to (5,2) | Zone 2: (-5,2) to (-2,3)
        // Example input: Zone 1: (-5,-5) to (0,0) | Zone 2: (-8,-8) to (-3,-3)
        String input = sc.nextLine();

        Pattern pattern = Pattern.compile("\\((-?\\d+)\\s*,\\s*(-?\\d+)\\)");
        Matcher matcher = pattern.matcher(input);

        int[] coords = new int[8];
        int index = 0;

        while (matcher.find() && index < 8) {
            coords[index++] = Integer.parseInt(matcher.group(1)); 
            coords[index++] = Integer.parseInt(matcher.group(2));
        }

        
        int z1x1 = coords[0], z1y1 = coords[1];
        int z1x2 = coords[2], z1y2 = coords[3];
        
        int z2x1 = coords[4], z2y1 = coords[5];
        int z2x2 = coords[6], z2y2 = coords[7];
    

    int width = Math.min(z1x2, z2x2) - Math.max(z1x1, z2x1);
    int height = Math.min(z1y2, z2y2) - Math.max(z1y1, z2y1);

    int area = Math.abs(width*height);

    if (width<=0 || height<=0) {
        System.out.println("Zones Overlap: No");
        sc.close();
        return;
    }
    System.out.println("Zones Overlap: Yes | Overlap Area: " + area + "sq.m");
    sc.close();
    }
 
}
