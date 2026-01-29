/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		int money = 100;
		while (money > 0) {
			 int winnings = slots(money);
			 if (winnings == -1) {
			 	break;
			 }
			 else {
			 	money = winnings;
			 }
		}
		System.out.println("You left the casino with $" + money);
		
	}
	public static int slots(int money) {
		Scanner sc = new Scanner(System.in);
		System.out.println("You got $" + money + ".00");
		System.out.print("Wanna gamble? (Y/N) : ");
		String input = sc.nextLine();
		if (input.equals("Yes") || input.equals("yes") || input.equals("Y") || input.equals("y")) {
			System.out.print("How much do you want to gamble?: $");
			int gambled = sc.nextInt();
			sc.nextLine();
			if ((gambled > 0) && (gambled <= money)) {
				money -= gambled;
				int first = (int)(Math.random() * 10);
				int second = (int)(Math.random() * 10);
				int third = (int)(Math.random() * 10);
				
				System.out.println("\n\n\n\n\n\n\n\n\n\n\n");
				System.out.println(first + " - " + second + " - " + third);
				System.out.println("\n");
				if (first == second && second == third) {
					System.out.println("You matched three numbers! You won big! (x3)");
					money += (gambled * 3);
					System.out.println("You made $" + (gambled * 3));
				}
				else if (first == second || second == third || third == first) {
					System.out.println("You matched two numbers! You won big! (x2)");
					money += (gambled * 2);
					System.out.println("You made $" + (gambled * 2));
				}
				else {
					System.out.println("Most gamblers quit before they win big!");
					System.out.println("You lost $" + (gambled));
				}
			}
			else {
				System.out.println("You can't put in that much money!");
			}
			System.out.println("---");
		}
		if (input.equals("No") || input.equals("no") || input.equals("N") || input.equals("n")) {
			return -1;
		}
		return money;
	}
}