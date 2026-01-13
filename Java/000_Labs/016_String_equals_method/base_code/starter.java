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
		
		System.out.println("Would you like to be a wizard, warrior, or rogue?");
		System.out.print("Please enter here: ");
		String answer = sc.nextLine();
		
		if(answer.equals("rogue"))
		{
		System.out.print("Rogue? Good choice!");	
		}
		else if(answer.equals("Warrior"))	
		{
		System.out.print("Warrior? Good choice!");	
		}	
		else if(answer.equals("Wizard"))	
		{
		System.out.print("Wizard? Good choice!");	
		}	
		else if(answer.equals("Rogue"))	
		{
		System.out.print("Rogue? Good choice!");	
		}	
		else if(answer.equals("warrior"))	
		{
		System.out.print("Warrior? Good choice!");	
		}	
		else if(answer.equals("wizard"))
		{
		System.out.print("Wizard? Good choice!");
		}	
		else
		{
		System.out.print("Maybe you should check your spelling, because your answer doesn't answer my question!");
		}
		
		
		
			
		
	}
}
