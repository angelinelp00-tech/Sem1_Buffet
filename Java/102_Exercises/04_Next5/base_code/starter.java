/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.print("Please enter a whole number here: ");
int number = sc.nextInt();

int number1 = number + 1;
int number2 = number + 2;
int number3 = number + 3;
int number4 = number + 4;
int number5 = number + 5;
int number1x = number * 2;
int number2x = number * 3;
int number3x = number * 4;
int number4x = number * 5;
int number5x = number * 6;
double numbernumber = number5x /6;
double number100 = numbernumber / 100;
double number10 = numbernumber /10;
System.out.println("The next 5 numbers are " + number1 + ", " + number2 + ", " + number3 + ", " + number4 + ", and " + number5);
System.out.println("The next 5 multiples of " + number + " are " + number1x + ", " + number2x + ", " + number3x + ", " + number4x + ", and " + number5x);
System.out.println(number + " divided by 100 is " + number100);
System.out.println(number + " divided by 10 is " + number10);
	}
}
