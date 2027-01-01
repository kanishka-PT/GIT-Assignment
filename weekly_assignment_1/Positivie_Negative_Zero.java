package weekly_assignment_1;

import java.util.Scanner;

public class Positivie_Negative_Zero {

	public static void main(String[] args) {
		/*if-else 
		 Input:
       Enter a number: -12
       Output:
        The number is negative */
   Scanner scanner = new Scanner(System.in);
   System.out.println("Enter a number:");
   int number = scanner.nextInt();
   if (number>0) 
	   System.out.println("The number is positive");
   else if (number<0)
	   System.out.println("The number is negative");
   else 
	   System.out.println("The number is zero");
	}
	
	/* Execution output  
	 
      The number is negative

	 */
}
