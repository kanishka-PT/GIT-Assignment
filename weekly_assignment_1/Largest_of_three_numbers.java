package weekly_assignment_1;

import java.util.Scanner;

public class Largest_of_three_numbers {

	public static void main(String[] args) {
		/* Input:
	Enter first number: 25
	Enter second number: 48
	Enter third number: 36
	Output:
	Largest number: 48 */
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter first number:");
		int firstnumber = scanner.nextInt();
		System.out.println("Enter second number:");
		int secondnumber = scanner.nextInt();
		System.out.println("Enter third number:");
		int thirdnumber = scanner.nextInt();
		
		if (firstnumber>=secondnumber && firstnumber>=thirdnumber)
			System.out.println("Largest number: " +firstnumber);
		else if (secondnumber>=firstnumber && secondnumber>= thirdnumber)
			System.out.println("Largest number: " +secondnumber);
		else
			System.out.println("Largest number: " +thirdnumber);
	}
	/*  Execution output  
	 
	Largest number: 48
	
	*/
	

}
