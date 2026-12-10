import java.util.Scanner;

public class Genebraldo {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        
        String item = sc.nextLine();
        double price = sc.nextDouble();
        double weekly = sc.nextDouble();
        double total = 0.0;
        int weeks = 0;
        
        while (total < price) {
            weeks = weeks + 1;
            total = total + weekly;
            System.out.printf("Week %d: P%.2f%n", weeks, total);
        }
    
    double extra = total - price;
    
    System.out.println("Item: " + item);
    System.out.println("Weeks Needed: " + weeks);
    System.out.printf("Extra Money: P%.2f", extra);
    }
}