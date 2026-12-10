import java.util.Scanner;

public class Genebraldo{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        final double ln = 18.5;
        final double overw = 25.0;
        
        String name = sc.nextLine();
        
        double weight = sc.nextDouble();
        
        double hCm = sc.nextDouble();
        
        double hM = hCm / 100.0;
        double bmi = weight / (hM * hM);
        
        boolean normal = bmi >= ln && bmi < overw;
        
        System.out.printf("Name: %s", name);
        System.out.printf("%nWeight: %.2f kg", weight);
        System.out.printf("%nHeight: %.2f m", hM);
        System.out.printf("%nBMI: %.2f", bmi);
        System.out.printf("%nNormal BMI: %b", normal);
    }
}