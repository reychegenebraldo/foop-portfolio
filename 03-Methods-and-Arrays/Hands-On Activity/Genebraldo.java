import java.util.Scanner;

void main() {
    Scanner sc = new Scanner(System.in);
    
    int [] numbers = new int[5];
    
    for(int i = 0; i < 5; i++) {
        numbers[i] = sc.nextInt();
        System.out.printf("Your favorite numbers are: %n");
    }
    
    for(int i = 0; i < 5; i++) {
        System.out.printf("Number %d: %d%n", i+1, numbers[i]);
    }
}