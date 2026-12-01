import java.util.Scanner;

public class IT26100664Lab6Q2C {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        int count = 1;
        String numbersEntered = ""; 
        int sum = 0; 

        System.out.println("Please enter 10 numbers: ");
        while(count <= 10){
            System.out.print("Enter number " + count + ": ");
            int numbers = input.nextInt();
            numbersEntered += numbers + " "; 
            count++;
            sum += numbers; 

        }
        System.out.println(" ");
        System.out.println("The numbers you entered are: ");
        System.out.println(numbersEntered);
        System.out.println(" ");

        double average = (double) sum / 10;
        System.out.println("Sum of the numbers: " + sum);
        System.out.println("Average of the numbers: " + average);
        
    }
}