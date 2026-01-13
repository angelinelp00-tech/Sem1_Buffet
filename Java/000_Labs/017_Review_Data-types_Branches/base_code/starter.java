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
		
		System.out.print("The name of your character will be: ");
		String name = sc.nextLine();
		System.out.print("Enter your character's title (ex: Slayer of Gods): ");
		String title = sc.nextLine();
		System.out.println("Would you like your character to be a rogue, wizard, or warrior?");
		System.out.print("Enter here: ");
		String role = sc.nextLine();
		
		if(role.equals("rogue"))
		{
		System.out.println("Rogue? Good choice!");	
		}
		else if(role.equals("Warrior"))	
		{
		System.out.println("Warrior? Good choice!");	
		}	
		else if(role.equals("Wizard"))	
		{
		System.out.println("Wizard? Good choice!");	
		}	
		else if(role.equals("Rogue"))	
		{
		System.out.println("Rogue? Good choice!");	
		}	
		else if(role.equals("warrior"))	
		{
		System.out.println("Warrior? Good choice!");	
		}	
		else if(role.equals("wizard"))
		{
		System.out.println("Wizard? Good choice!");
		}	
		else
		{
		System.out.println("Maybe you should check your spelling, because your answer doesn't answer my question!");
		System.out.print("Please answer the question correctly here: ");
		String role2 = sc.nextLine();
		role = role2;
			
			if(role2.equals("rogue"))
		{
		System.out.println("Rogue? Good choice!");	
		}
		else if(role2.equals("Warrior"))	
		{
		System.out.println("Warrior? Good choice!");	
		}	
		else if(role2.equals("Wizard"))	
		{
		System.out.println("Wizard? Good choice!");	
		}	
		else if(role2.equals("Rogue"))	
		{
		System.out.println("Rogue? Good choice!");	
		}	
		else if(role2.equals("warrior"))	
		{
		System.out.println("Warrior? Good choice!");	
		}	
		else if(role2.equals("wizard"))
		{
		System.out.println("Wizard? Good choice!");
		}
		}
		
		System.out.println();
		System.out.println("You have 20 skill points to spend on the following traits:");
		System.out.println("Strength: Buff and abble to carry larger items/objects.");
		System.out.println("Dexterity: Agile and moves quickly.");
		System.out.println("Charisma: How personable.");
		System.out.println("Intelligence: Better at magic spells.");
		System.out.println();
		System.out.println("Now you get to spend your points!");
		
		System.out.print("Strength (1-10): ");
		int strength = sc.nextInt();
		if(strength < 0 || strength > 10){
			System.out.print("Please input a value from 1 - 10. Strength: (1-10): ");
			int strength2 = sc.nextInt();
			strength = strength2;
		}
		int points = (20 - strength);
		System.out.println("You have " + points + " left to spend.");
		
		
		System.out.print("Dexterity (1-10): ");
		int dex = sc.nextInt();
		if(dex < 0 || dex > 10){
			System.out.print("Please input a value from 1 - 10. Dexterity: (1-10): ");
			int dex2 = sc.nextInt();
			dex = dex2;
		}
		points = (20 - strength - dex);
		System.out.println("You have " + points + " left to spend.");
		
		
		System.out.print("Charisma (1-10): ");
		int charisma = sc.nextInt();
		if(charisma < 0 || charisma > 10){
			System.out.print("Please input a value from 1 - 10. Charisma: (1-10): ");
			int charisma2 = sc.nextInt();
			charisma = charisma2;
		}
		points = (20 - strength - dex - charisma);
		if(points > -1){
		System.out.println("You have " + points + " left to spend.");
		}
		else{
		System.out.print("You don't have enough points. Please input a smaller value here: ");
		int charisma3 = sc.nextInt();
		charisma3 = charisma;
		}
	
		
		System.out.print("Intelligence (1-10): ");
		int intel = sc.nextInt();
		if(intel < -1 || intel > 10){
			System.out.print("Please input a value from 1 - 10. Intelligence: (1-10): ");
			int intel2 = sc.nextInt();
			intel = intel2;
		}
		points = (20 - strength - dex - charisma - intel);
		if(points > (-1)){
		System.out.println("You have " + points + " left to spend.");
		}
		else{
		System.out.print("You don't have enough points. Please input a smaller value here: ");
		int intel3 = sc.nextInt();
		intel3 = intel;
		}
		
		System.out.println();
		System.out.println("Your character is " + name + ", " + title + ".");
		System.out.println(name + " is a " + role + " with the following stats:");
		System.out.println("Strength: " + strength);
		System.out.println("Dexterity: " + dex);
		System.out.println("Charisma: " + charisma);
		System.out.println("Intelligence: " + intel);
		System.out.println();
		System.out.println("Good luck on your quest " + name);
		
		
	}
}
