import java.util.Scanner;

public class Genebraldo {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        
        final double boatFare = 30.0;
        final double beachEntrance = 150.0;
        final double cottage = 1500.0;
        
        String leader = sc.nextLine();
        int numberPeople = sc.nextInt();
        int travelTime = sc.nextInt();
        double budget = sc.nextDouble();
        
        double boatFareTotal = numberPeople * boatFare * 2;
        double beachEntranceTotal = beachEntrance * numberPeople;
        double total = boatFareTotal + beachEntranceTotal + cottage;
        double costPPerson = total / numberPeople;
        
        int hours = travelTime / 60;
        int minutes = travelTime % 60;
        
        boolean costWithinBudget = costPPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n",  leader);
        System.out.printf("Group Size: %d%n", numberPeople);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatFareTotal);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", beachEntranceTotal);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", costPPerson);
        System.out.printf("Travel Time: %d hr %d min%n", hours, minutes);
        System.out.printf("Within Budget: %b%n", costWithinBudget);
        

    }
}