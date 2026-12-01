import java.util.Scanner;

public class IT26100664Lab6Q3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int count = 0;
        double sumOfNumbers = 0;
        System.out.println("Enter positive integers (terminate input with -99): ");

        while(true){
            System.out.print("Enter a number: ");
            int number = input.nextInt();  
            if(number == -99){
                break;

            }

            if(number < 0){
                System.out.println("Invalid input! Please enter a positive integer.");
                continue; 

            }
            sumOfNumbers += Math.pow(number, 2); 
            count++;
        }
        System.out.println(" ");
        if(count > 0){
            double meansOfSquares = sumOfNumbers / count;
            double rootMeanSquare = Math.sqrt(meansOfSquares); 
            System.out.println("The Root mean square (RMS) is: " + rootMeanSquare);
        }
    }
}