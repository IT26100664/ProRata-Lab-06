import java.util.Scanner;
public class  IT26100664Lab6Q1{
	public static void main(String[] arg){
		Scanner input = new Scanner(System.in);
		
		// declare the variable
		double  square;
		double squareroot;
		double number;
		
		//user input
		System.out.print("Enter a number : ");
		number = input.nextDouble();
		
		square = number * number;//the square
		squareroot =  Math.sqrt(number);//the squareroot
		
		//output
		System.out.println();
		System.out.println("The square of " + number + " is :" + square);
		System.out.println("The square root of " + number + " is :" + squareroot);
	}
}
