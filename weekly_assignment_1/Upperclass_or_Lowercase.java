package weekly_assignment_1;

import java.util.Scanner;

public class Upperclass_or_Lowercase {

	public static void main(String[] args) {
		/* Input:
        Enter a character: G
		Output:
		G is an uppercase letter.*/
		//A=65-90, a=97-122
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a character: ");
		char Alphabet= scanner.next().charAt(0);
		int value = Alphabet;
		if (value>=65 && value<=90)
			System.out.println(Alphabet +" is an uppercase letter.");
		else if (value>=97 && value<=122)
			System.out.println(Alphabet +" is a lowercase letter");
		else 
			System.out.println(Alphabet +" is not an alphabet");
		

	}
			/* Execution output
			 
			 G is an uppercase letter.
			 */
}
