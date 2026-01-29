/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		System.out.print("What is your name? :");
		String name = sc.nextLine();
		System.out.print("How many times? : ");
		int times = sc.nextInt();
		int round = 0;
		
		while (round < times) {
			round++;
			System.out.println(round + ". " + name);
		}
	}
}
