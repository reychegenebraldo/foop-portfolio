import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input?");
        int count = sc.nextInt();
        
        int[] grades = new int[count];

        
        for (int i = 0; i < count; i++) {
            System.out.printf("Enter grade %d: ", i+1);
            grades[i] = sc.nextInt();
        }
        
        int pass = 0;
        int fail = 0;  
        
        for (int i = 0; i < count; i++) {
            if (grades [i] >= 75) {
                pass = pass + 1;
            } else {
                fail = fail + 1;
            }
        }
        
        System.out.printf("%nResults:");
        System.out.printf("%nPass: %d", pass);
        System.out.printf("%nFail: %d", fail);
    }
}