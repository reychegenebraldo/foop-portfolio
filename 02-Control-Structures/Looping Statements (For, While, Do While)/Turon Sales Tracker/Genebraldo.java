import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        final double price = 15.00;
        final int soldOut = 120;
        Scanner sc = new Scanner(System.in);
        int days = sc.nextInt();
        
        int totalPieces = 0;
        int soldOutDays = 0;
        int day = 1;
        while (day <= days) {
            int pieces = sc.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalPieces += pieces;
            if (pieces >= soldOut) {
                soldOutDays++;
            }
            day++;
        }
        
        double sales = totalPieces * price;
        double average = (double) totalPieces / days;
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOutDays);
    }
}