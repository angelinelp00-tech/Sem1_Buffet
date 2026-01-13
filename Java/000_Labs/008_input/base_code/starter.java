/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);

		System.out.print("Please enter your first name here and press return: ");
		String name = sc.nextLine();
		
		System.out.print("Now enter your age (in years) here: ");
		int age = sc.nextInt();
		
		System.out.print("Enter your birth year (using numbers only): ");
		int byear = sc.nextInt();
		
		System.out.print("Your birth month (using numbers): ");
		int bmonth = sc.nextInt();
		
		System.out.print("And your birth day (using numbers): ");
		int bday = sc.nextInt();
		
		System.out.println("Here's a random question; how many cents is a buck fifty?");
		System.out.print("Enter your answer here (using numbers only): ");
		int question = sc.nextInt();
		
		System.out.println("Okay. Here's what I learned about you from this questionnaire:");
		System.out.print("Your name is " + name + ", you are " + age + " years old, your date of birth was " + bmonth + "/" + bday + "/" + byear + ", and according to you, a buck fifty is equal to " + question + " cents.");

	}
}
