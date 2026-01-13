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
		
		System.out.print("Enter a word: ");
		String word = sc.nextLine();
		
		if(word.equals("cat")){
		System.out.println("                                   _      ");
		System.out.println("     /\\__/\\_______________________//                  ");
		System.out.println("    ( . .                         /     ");
		System.out.println("     \\ ___ _________________ ___ /      ");
		System.out.println("      U   U                 U   U      ");
		}
		else if(word.equals("rock")){
		System.out.println("    ___________ ");
		System.out.println("   /           \\__        ");
		System.out.println("  (               \\   ");
		System.out.println("   \\_______________)");
		}
		else if(word.equals("face")){
		System.out.println("     _     _      ");
		System.out.println("  (  0 __ 0 )");
		}
		else{
		System.out.print("Invalid Input");
		}
		
	}
}
