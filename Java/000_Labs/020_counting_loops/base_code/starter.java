/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Please enter your name here: ");
		String name = sc.nextLine();
		System.out.print("Now enter the number of times you want your name to be printed (whole number only): ");
		int times = sc.nextInt();
		
		System.out.println();
		
		int x = 0;
		while(true){
			if(x == times){
				System.out.println();
				break;
			}
			System.out.print(" " + name + " ");
			x = x + 1;
		}
		System.out.println();
		System.out.print("Believe it or not, this is your name printed " + times + " times!");
		
	}
}
