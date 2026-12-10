import java.util.Scanner;

public class Genebraldo {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        
        int firstFloor = sc.nextInt();
        int lastFloor = sc.nextInt();
        int unitsPerFloor = sc.nextInt();
        int totalUnits = 0;
        
        for (int floor = firstFloor; floor <= lastFloor; floor++) {
            if (floor == 13) {
                continue;
            }
            
            System.out.print("Floor " + floor + ":");
            for (int unit = 1; unit <= unitsPerFloor; unit++) {
                int unitNumber = floor * 100 + unit;
                System.out.printf(" %d", unitNumber);
                totalUnits = totalUnits + 1;
            }
            System.out.println();
        }
        
        System.out.println("Total Units: " + totalUnits);
    }
}