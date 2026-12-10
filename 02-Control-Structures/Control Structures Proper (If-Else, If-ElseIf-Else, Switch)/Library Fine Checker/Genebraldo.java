import java.util.Scanner;

public class Genebraldo {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        
        String borrower = sc.nextLine();
        char type = sc.next().charAt(0);
        int daysOverdue = sc.nextInt();
        
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        } else if (type == 'F') {
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        
        double fine = daysOverdue * ratePerDay;
        
        String fineMoreThanHundred;
        if (fine >= 100.00) {
            fineMoreThanHundred = "Suspended";
        } else {
            fineMoreThanHundred = "Allowed";
        }
        
        
        System.out.printf("Borrower: %s%n", borrower);
        System.out.printf("Days Overdue: %d%n", daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.printf("Borrowing: %s%n", fineMoreThanHundred);
    }
}