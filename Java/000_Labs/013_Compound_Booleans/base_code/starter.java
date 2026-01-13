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
		
		System.out.print("Please enter a whole number here: ");
		int a = sc.nextInt();
		System.out.print("Please enter another whole number: ");
		int b = sc.nextInt();
		System.out.print("Now enter your last whole number: ");
		int c = sc.nextInt();
		
		if((a < b) && (c < b)){
		System.out.println(b + " is the greatest number out of the three numbers that you entered,");
		}
		if((a < c) && (b < c)){
		System.out.println(c + " is the greatest number out of the three numbers that you entered,");
		}
		if((c < a) && (b < a)){
		System.out.println(a + " is the greatest number out of the three numbers that you entered,");
		}
		if((a < b) && (a < c)){
		System.out.println("and " + a + " is the smallest number.");
		}
		if((c < a) && (c < b)){
		System.out.println("and " + c + " is the smallest number.");
		}
		if((b < a) && (b < c)){
		System.out.println("and " + b + " is the smallest number.");
		}
		
		
	}
}
