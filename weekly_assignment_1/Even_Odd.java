package weekly_assignment_1;

import java.util.Scanner;

public class Even_Odd {

	public static void main(String[] args) {
		/* Even-odd
		Input:
        Enter a number: 17
        Output:
        17 is an odd number.
		 */
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number:");	
		int number = scanner.nextInt();
		if (number%2 == 0)
			System.out.println(number + " is an even number.");
		else 
			System.out.println(number + " is an odd number.");
		

	}
	/* Execution output  
	 
	 17 is an odd number.
	 */

}
