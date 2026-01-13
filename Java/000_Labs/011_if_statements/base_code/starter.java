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
		
		System.out.print("Please enter a whole number between 0 and 100: ");
		int a = sc.nextInt();
		
		System.out.print("Now enter another whole number between 0 and 100 here: ");
		int b = sc.nextInt();
		
		boolean c = a != b;
		if(c)
		{
		System.out.println("The numbers you entered are different.");
		}
		
		boolean d = a == b;
		if(d)
		{
		System.out.println("The numbers you entered are the same.");
		}
		
		
	}
}
