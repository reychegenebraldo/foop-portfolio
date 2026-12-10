import java.util.Scanner;

public class Genebraldo {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        
        final double PRICE = 85.0;
        final double WEIGHT = 0.35;
        final int HOLDS = 8;
        
        int packsOrdered = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double cash = sc.nextDouble();
        
        int totalWeight = (int) (WEIGHT * packsOrdered);
        int fullBoxes = packsOrdered / HOLDS;
        int extraPacks = packsOrdered % HOLDS;
        double cost = packsOrdered * PRICE;
        double change = cash - cost;
        boolean paidExactAmount = (cash == cost);
        
        
        System.out.println("Customer: " + name);
        System.out.println("Packs: " + packsOrdered);
        System.out.println("Total Weight: " + totalWeight + " kg");
        System.out.println("Full Boxes: " + fullBoxes);
        System.out.println("Extra Packs: " + extraPacks);
        System.out.printf("Total cost: P%.2f", cost);
        System.out.printf("%nCash: P%.2f", cash);
        System.out.printf("%nChange: P%.2f", change);
        System.out.printf("%nExact Payment: %b", paidExactAmount);
    }
}