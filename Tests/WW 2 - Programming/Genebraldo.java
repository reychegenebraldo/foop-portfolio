import java.util.Scanner;

public class Genebraldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double MINIMUM_FARE = 13.00;
        final double PER_KM = 1.80;
        final double DISCOUNT = 0.20;
        int numPassengers = input.nextInt();
        double totalFare = 0.0;
        
        for (int i = 1; i <= numPassengers; i++) {
            char type = input.next().charAt(0);
            double km = input.nextDouble();
            
            double baseFare;
            if (km <= 4.0) {
                baseFare = MINIMUM_FARE;
            } else {
                baseFare = MINIMUM_FARE + (km - 4.0) * PER_KM;
            }
            
            double finalFare;
            if (type == 'S' || type == 'C' || type == 'P') {
                finalFare = baseFare - baseFare * DISCOUNT;
            } else {
                finalFare = baseFare;
            }
            
            String typeName;
            if (type == 'S') {
                typeName = "Student";
            } else if (type == 'C') {
                typeName = "Senior Citizen";
            } else if (type == 'P') {
                typeName = "PWD";
            } else {
                typeName = "Regular";
            }
            
            totalFare += finalFare;
            System.out.printf("Passenger %d: %s, %.1f km, P%.2f\n", i, typeName, km, finalFare);
        }
        
        System.out.printf("Total Fare: P%.2f\n", totalFare);
    }
}