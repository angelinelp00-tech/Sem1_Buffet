/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter 2 numbers to create a range for our random number.");
		System.out.print("Please enter an whole number here: ");
		int a = sc.nextInt();
		System.out.print("Please enter another whole number here (greater than your first number): ");
		int b = sc.nextInt();
		
		System.out.println("Your range is " + a + " to " + b + ".");
		System.out.println("Below are 5 random numbers generated in your range:");
		System.out.print((int)(Math.random()*(b - a) + a));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(b - a) + a));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(b - a) + a));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(b - a) + a));
		System.out.print(", and ");
		System.out.print((int)(Math.random()*(b - a) + a));
		
		
		
	}
}
