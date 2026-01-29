/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a phrase: ");
		String before = sc.nextLine() + " ";
		System.out.println("You entered " + before + "\n\n");
		int lastIndex = before.length() - 1;
		int currentIndex = before.length() - 1;
		while(lastIndex >= 0) {
			if (before.lastIndexOf(" ", currentIndex) == -1) {
				System.out.println(" " + before.substring(0, lastIndex));
				break;
			}
			System.out.print(before.substring(currentIndex, lastIndex));
			lastIndex = currentIndex;
			currentIndex = before.lastIndexOf(" ", currentIndex - 1);
		}
	}
}
