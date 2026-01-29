/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int [] arr = new int[20];
		System.out.println("20 random numbers: ");
		for (int i = 0; i < 20; i++) {
			arr[i] = (int)(Math.random() * 10 + 1);
			System.out.print(arr[i] + " ");
		}
		
		int x = (int)(Math.random() * 10 + 1);
		System.out.println("Looking for duplicates of " + x);
		int count = 0;
		for (int i = 0; i < 20; i++) {
			if (arr[i] == x) {
				count++;
			}
		}
		
		System.out.println("Looking for two in a rows");
		
		for (int i = 0; i < 19; i++) {
			if (arr[i] == arr[i + 1]) {
				System.out.println("Duplicate found: Number " + arr[i] + " at indexes " + i + " and " + (i + 1));
			}
		}
	}
}
