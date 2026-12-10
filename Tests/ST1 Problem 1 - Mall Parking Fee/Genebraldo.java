import java.util.Scanner;

public class Genebraldo {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        String plateNumber = input.nextLine();
        char vehicleType = input.next().charAt(0);
        int hoursParked = input.nextInt();
        
        String vehicleName = "";
        double baseFee = 0.00;
        double hourlyRate = 0.00;
        boolean validType = true;
        
        if (vehicleType == 'C') {
            vehicleName = "Car";
            baseFee = 50.00;
            hourlyRate = 20.00;
        } else if (vehicleType == 'M') {
            vehicleName = "Motorcycle";
            baseFee = 30.00;
            hourlyRate = 10.00;
        } else {
            validType = false;
        }
        
        if (validType) {
            double parkingFee = baseFee;
            if (hoursParked > 3) {
                parkingFee = baseFee + (hoursParked - 3) * hourlyRate;
            }
            
            double overnightFee = 0.00;
            if (hoursParked > 12) {
                overnightFee = 150.00;
            }
            
            double total = parkingFee + overnightFee;
            
            System.out.println("Plate Number: " + plateNumber);
            System.out.println("Vehicle: " + vehicleName);
            System.out.println("Hours Parked: " + hoursParked);
            System.out.printf("Parking Fee: P%.2f%n", parkingFee);
            System.out.printf("Overnight Fee: P%.2f%n", overnightFee);
            System.out.printf("Total: P%.2f%n", total);
        } else {
            System.out.println("Invalid vehicle type.");
        }
    }
}