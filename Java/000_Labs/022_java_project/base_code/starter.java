/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to Los Vegas!");
		System.out.println("Here are the rules to play slots:");
		System.out.println("1. You will start with $100.");
		System.out.println("2. You will choose the amount of money you would like to bet (must be smaller than how much you have).");
		System.out.println("3. If two of the numbers you spin are the same, your money doubles, and if three of the numbers are the same, your money triples.");
		System.out.println("4. You may choose to stop anytime by betting $0.");
		System.out.println("------------------------------------------------------------------------------------------------------------------------------------------");
		
		System.out.print("Would you like to play slots? Please enter Yes/yes/Y/y if yes: ");
		String play = sc.nextLine();
		if(play.equals("Yes") || play.equals("yes") || play.equals("Y") || play.equals("y")){
			System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");
			
			int money = 100;
			int bet = 0;
			while(true){
				System.out.print("How much would you like to bet (whole numbers only)? ");
				bet = sc.nextInt();
			 
				if(bet == 0){
					System.out.print("Aw you gave up? We hope to see you again!");
					break;
				}
				
				while(bet > money){
					System.out.println("You cannot bet more money than you have. Please enter a smaller number: ");
					bet = sc.nextInt();
					
					
				}
				
				int number1 = (int)(Math.random()*10 + 1);
				int number2 = (int)(Math.random()*10 + 1);
				int number3 = (int)(Math.random()*10 + 1);
				System.out.println(number1 + " | " + number2 + " | " + number3);
				
				if(number1 == 10 && number2 == 10 && number3 == 10){
					money = money - bet + (bet * 10);
					System.out.println("YOU JUST WON THE HIDDEN JACKPOT! YOUR BLANCE HAS BEEN TRIPLED! YOUR BALANCE IS NOW $" + money + "!");
				}
				else if(number1 == number2 && number2 == number3){
					money = money - bet + (bet * 3);
					System.out.println("Congrats! Your balance is now $" + money + "!");
				}
				else if((number1 == number2 && number2 != number3) || ((number1 == number3 && number3 != number2)) || (number2 == number3 && number3 != number1)){
					money = money - bet + (bet * 2);
					System.out.println("Congrats! Your balance is now $" + money + "!");
				}
				else{
					money = money - bet;
					System.out.println("That was an unlucky roll. Maybe you should try again? Your balance is now $" + money + ".");
				}
				
				if(money == 0){
					System.out.println("You ran out of money!");
					break;
				}
			}
			
		}
		
		else{
			System.out.println("Good choice! You can keep your $100 and buy yourself a nice steak dinner!");
		}
		

		
		
		 
	}
}
