package weekly_assignment_1;

import java.util.Scanner;

public class Explicit_Type_casting {

	public static void main(String[] args) {
		
		/*Input:
		Enter a decimal number: 45.78
		Output:
		Original value: 45.78
		Converted integer value: 45*/
		
		Scanner scanner =new Scanner(System.in);
		System.out.println("Enter a decimal number:");
		double originalValue= scanner.nextDouble();
		
		System.out.println("Original value:" +originalValue);
		
		int convertedInteger = (int) originalValue;
		System.out.println("Converted integer value:" +convertedInteger);
		

		/* Execution output report 
		 
		 
         Original value:45.78
         Converted integer value:45

		 */
	}


}
