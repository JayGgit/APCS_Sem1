/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Name: ");
		String name = sc.nextLine();
		
		System.out.print("Age: ");
		int age = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Birthday Month (In numbers?): ");
		int month = sc.nextInt();
		
		System.out.print("Birthday day: ");
		int day = sc.nextInt();
		
		System.out.print("Birthday year: ");
		int year = sc.nextInt();
		
		System.out.print("How much is a buck fifty? : ");
		double buck = sc.nextDouble();
		
		System.out.println("Hello, " + name + ". You were born on " + month + "/" + day + "/" + year + ". You said a buck fifty was " + buck + ".");
	}
}
