/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		int playedRun = (int)(Math.random() * 3);
		System.out.println(playedRun);
		Scanner sc = new Scanner(System.in);
		String answer;
		
		if (playedRun == 0) {
			System.out.println("What is a man-made body of water called?");
			answer = sc.nextLine().toLowerCase();
			if (answer.equals("pool")) {
				System.out.println("You got it");
			}
			else {
				System.out.println("Wrong. Here's a hint. It's your last name without an e.");
				answer = sc.nextLine().toLowerCase();
				if (answer.equals("pool")) {
					System.out.println("You got it");
				}
				else {
					System.out.println("Wrong.");
				}
			}
		}
		if (playedRun == 1) {
			System.out.println("What is the 43rd president of the United States first name");
			answer = sc.nextLine().toLowerCase();
			if (answer.equals("george")) {
				System.out.println("You got it");
			}
			else {
				System.out.println("Wrong. Here's a hint. He is still alive");
				answer = sc.nextLine().toLowerCase();
				if (answer.equals("george")) {
					System.out.println("You got it");
				}
				else {
					System.out.println("Wrong.");
				}
			}
		}
		if (playedRun == 2) {
			System.out.println("What is half of 134");
			answer = sc.nextLine().toLowerCase();
			if (answer.equals("67")) {
				System.out.println("You got it");
			}
			else {
				System.out.println("Wrong. Here's a hint. It's something after 66.");
				answer = sc.nextLine().toLowerCase();
				if (answer.equals("67")) {
					System.out.println("You got it");
				}
				else {
					System.out.println("Wrong.");
				}
			}
		}
	}
}
