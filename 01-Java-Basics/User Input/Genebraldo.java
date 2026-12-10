import java.util.Scanner;

public class Genebraldo{
    public static void main(String [] args){
        
        double writtenWorkP = 0.20;
        double perfTaskP = 0.50;
        double examP = 0.30;
        double passingG = 75.00;
        
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Name: ");
        String name = sc.nextLine();
        
        System.out.print("Written Work: ");
        double writtenWork = sc.nextDouble();
        
        System.out.print("Performance Task: ");
        double perfTask = sc.nextDouble();
        
        
        double gradeBeforeExam = (writtenWork * writtenWorkP) + (perfTask * perfTaskP);
        double examNeed = (passingG - gradeBeforeExam) / examP;
        double highestPossibleGrade = (100 * examP) + gradeBeforeExam;
        
        System.out.printf("Name: %s%nWritten Work: %.2f%n", name, writtenWork);
        System.out.printf("Performance Task: %.2f%n", perfTask);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examNeed);
        System.out.printf("Highest Possible Grade: %.2f", highestPossibleGrade);
    }
}
