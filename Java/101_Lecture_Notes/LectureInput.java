/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Costco's Food Court!");
        System.out.println("Here's our menu:");
        System.out.println("1. 🍕 Pepperoni Pizza Slice - $1.99");
        System.out.println("2. 🧀🍕 Cheese Pizza Slice - $1.99");
        System.out.println("3. 🍗🥖 Chicken Bake - $4.99");
        System.out.println("4. 🌭 Hot Dog - $1.50");
        System.out.println("5. 🍪 Chocolate Chip Cookie - $1.50");
        System.out.println("6. 🥖 Churro - $1.50");
        System.out.println("7. 🍦🍓 Vanilla Sundae with Strawberry Sauce - $2.50");
        System.out.println("8. 🍦🍫Vanilla Sundae with Chocolate Sauce - $2.50");
        
        System.out.println("Who's order is this? Please enter below:");
        String name = sc.nextLine();
        System.out.println("How many Pepperoni Pizza Slices do you want? Enter below:");
        int item1 = sc.nextInt();
        System.out.println("How many Cheese Pizza Slices do you want? Enter below:");
        int item2 = sc.nextInt();
        System.out.println("How many Chicken Bakes do you want? Enter below:");
        int item3 = sc.nextInt();
        System.out.println("How many Hot Dogs do you want? Enter below:");
        int item4 = sc.nextInt();
        System.out.println("How many Chocolate Chip Cookies do you want? Enter below:");
        int item5 = sc.nextInt();
        System.out.println("How many Churros do you want? Enter below:");
        int item6 = sc.nextInt();
        System.out.println("How many Vanilla Sundaes with Strawberry Sauce do you want? Enter below:");
        int item7 = sc.nextInt();
        System.out.println("How many Vanilla Sundaes with Chocolate Sauce do you want? Enter below:");
        int item8 = sc.nextInt();
        
        double price1 = item1 * 1.99;
        double price2 = item2 * 1.99;
        double price3 = item3 * 4.99;
        double price4 = item4 * 1.50;
        double price5 = item5 * 1.50;
        double price6 = item6 * 1.50;
        double price7 = item7 * 2.50;
        double price8 = item8 * 2.50;
        
        System.out.println();
        System.out.println("How much do you want to tip? Please enter below:");
        double tip = sc.nextDouble();
        
        double total = price1 + price2 + price3 + price4 + price5 + price6 + price7 + price8 + tip;
        
        System.out.println();
        System.out.println("------------------------------");
        System.out.println(name + "'s Receipt:");
        System.out.println(item1 + " x Pepperoni Pizza Slice = $" + price1);
        System.out.println(item2 + " x Cheese Pizza Slice = $" + price2);
        System.out.println(item3 + " x Chicken Bake = $" + price3);
        System.out.println(item4 + " x Hot Dog = $" + price4);
        System.out.println(item5 + " x Chocolate Chip Cookie = $" + price5);
        System.out.println(item6 + " x Churro = $" + price6);
        System.out.println(item7 + " x Vanilla Sundae with Strawberry Sauce = $" + price7);
        System.out.println(item8 + " x Vanilla Sundae with Strawberry Sauce = $" + price8);
        System.out.println("Tip = $" + tip);
        System.out.println("-------------------------------");
        System.out.println("Grand Total: " + total);





        

        
	}
}
