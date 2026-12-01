import java.util.Scanner;

public class IT26100664Lab6Q2B{
	public static void main(String[] arg){
	
	Scanner input = new Scanner(System.in);
		
		int[] number = new int[10 ];// array for store a numbers
		int count;
		
		System.out.println("Please enter 10 Numbers :");
		
		//user input statement
		for(count = 0;count<10;count++){
			System.out.print("Eneter number" + (count+1) + " : ");
			number[count] = input.nextInt();
		}
		
		//Getting the entered numbers as a seperate output
		System.out.println();
		System.out.println("The numbers is entered are : ");
		for(count = 0;count<10;count++){
			System.out.print(number[count] + " ");
		}
	}
}