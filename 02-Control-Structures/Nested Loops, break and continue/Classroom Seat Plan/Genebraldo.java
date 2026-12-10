import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        int seat = 1;
        
        for (int row = 1; row <= rows; row++) {
            System.out.print("Row " + row + ":");
            for (int col = 1; col <= columns; col++) {
                System.out.printf("%4d", seat);
                seat = seat + 1;
            }
            System.out.println();
        }
        
        System.out.println("Total Seats: " + (rows * columns));
    }
}