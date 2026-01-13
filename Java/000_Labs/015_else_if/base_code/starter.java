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
		System.out.println("Welcome back to the number guessing game.");
		System.out.print("Please enter your guess here (it must be a whole number from 1 through 1000): ");
		int guess = sc.nextInt();
		int number = ((int)(Math.random()*1000));
		
		if(number == guess)
		{
		System.out.print("Holy cow, you guessed the correct number! You only had a 0.001% chance to get that right! Can you read my mind?");
		}
		else if(guess < number)
		{
		System.out.print("Wow I totally expected you to guess the number because there was a 0.001% chance you would! Unfortunately for you, your guess was just a bit smaller than the one I was thinking of. My number was " + number + ".");
		}
		else
		{
		System.out.print("Wow I totally expected you to guess the number because there was a 0.001% chance you would! Unfortunately for you, your guess was just a bit larger than the one I was thinking of. My number was " + number + ".");
		}
		
	}
}
