import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        double[] sales = new double[7];
        
        for (int i = 0; i < sales.length; i++) {
            sales[i] = input.nextDouble();
        }
        
        for (int i = 0; i < sales.length; i++) {
            System.out.printf("%s: P%.2f\n", days[i], sales[i]);
        }
        
        double total = getTotal(sales);
        System.out.printf("Total: P%.2f\n", total);
        
        double average = getAverage(sales);
        System.out.printf("Average: P%.2f\n", average);
        
        int bestIndex = getBestDay(sales);
        System.out.printf("Best Day: %s (P%.2f)\n", days[bestIndex], sales[bestIndex]);
        
        int daysBelowAverage = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < average) {
                daysBelowAverage++;
            }
        }
        System.out.println("Days Below Average: " + daysBelowAverage);
        
        input.close();
    }
    
    public static double getTotal(double[] sales) {
        double total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }
        return total;
    }
    public static double getAverage(double[] sales) {
        return getTotal(sales) / sales.length;
    }
    
    public static int getBestDay(double[] sales) {
        int bestIndex = 0;
        
        for (int i = 1; i < sales.length; i++) {
            if (sales[i] > sales[bestIndex]) {
                bestIndex = i;
            }
        }
        return bestIndex;
    }
}