import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String exercise = sc.nextLine();
        int sets = sc.nextInt();
        int reps = sc.nextInt();
        int totalReps = 0;
        
        System.out.println("Exercise: " + exercise);
        
        for (int set = 1; set <= sets; set++) {
            System.out.print("Set " + set + ":");
            for (int rep = 1; rep <= reps; rep++) {
                System.out.printf(" %d", rep);
                totalReps = totalReps + 1;
            }
            System.out.println();
        }
        System.out.println("Total Reps: " + totalReps);
    }
}