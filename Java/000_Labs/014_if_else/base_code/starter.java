/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("This is the number guessing game.");
		System.out.print("Please type your guess here (it must be a whole number from 1 through 1000): ");
		int guess = sc.nextInt();
		int number = ((int)(Math.random()*1000));
		
		if(number == guess)
		{
		System.out.print("Congrats! You just guessed the number I was thinking of even though you only had a 0.001% chance of doing so!");
		}
		else
		{
		System.out.print("Ha! You thought that a 0.001% chance rate was high enough for you to guess the number I was thinking of? I think you need to get a reality check.");
		}
	}
}
