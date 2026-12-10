import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        int q1 = sc.nextInt();
        int q2 = sc.nextInt();
        int q3 = sc.nextInt();
        int q4 = sc.nextInt();
        
        double avg = (q1 + q2 + q3 +q4) / 4.0;
        
        String descriptor;
        if (avg >= 90.0) {
            descriptor = "Outstanding";
        } else if (avg >= 85.0) {
            descriptor = " Very Satisfactory";
        } else if (avg >= 80.0) {
            descriptor = "Satisfactory";
        } else if (avg >= 75.0) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did not Meet Expectations";
        }
        
        String remarks;
        if (avg >= 75.0) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        
        String honor;
        if (avg >= 98.0) {
            honor = "With Highest Honors";
        } else if (avg >= 95.0) {
            honor = " With High Honors";
        } else if (avg >= 90.0) {
            honor = "With Honors";
        } else {
            honor = "None";
        }
        
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", avg);
        System.out.printf("Descriptor: %s%n", descriptor);
        System.out.printf("Remarks: %s%n", remarks);
        System.out.printf("Honor: %s%n", honor);
    }   
}