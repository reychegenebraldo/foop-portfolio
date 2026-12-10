import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        final int goal = 10000;
        Scanner sc = new Scanner(System.in);
        int days = sc.nextInt();
        
        int total = 0;
        int goalDays = 0;
        int day = 1;
        while (day <= days) {
            int step = sc.nextInt();
            System.out.println("Day " + day + ": " + step + " steps");
            total += step;
            if (step >= goal) {
                goalDays++;
            }
            day++;
        }
        
        double average = (double) total / days;
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
    }
}