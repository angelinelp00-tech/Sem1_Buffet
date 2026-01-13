/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many stars would you like? Please enter here: ");
		int numStars = sc.nextInt();
		
		int count = 0;
		int rows = 0;
		while(rows < numStars){
			while(count < rows + 1){
				System.out.print("*");
				count = count + 1;
			}
			System.out.println();
			count = 0;
			rows = rows + 1;
		}
		
	}
}

	





