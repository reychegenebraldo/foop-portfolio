import java.util.Scanner;

public class Genebraldo {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        final double price = 285.0;
        final int packSize = 5;
        
        int shirts = sc.nextInt();
        sc.nextLine();
        
        String name = sc.nextLine();
        String size = sc.nextLine();
        double amount = sc.nextDouble();
        char sizeLetter = size.charAt(0);
        
        int fullPacks = shirts / packSize;
        int looseShirts = shirts % packSize;
        double total = price * shirts;
        double balance = total - amount;
        int percentPaid = (int) (amount / total * 100);
        boolean fullyPaid = amount >= total;
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", sizeLetter);
        System.out.printf("Shirts: %d%n", shirts);
        System.out.printf("Packs of 5: %d%n", fullPacks);
        System.out.printf("Loose Shirts: %d%n", looseShirts);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", amount);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percentPaid);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
        
    }
}