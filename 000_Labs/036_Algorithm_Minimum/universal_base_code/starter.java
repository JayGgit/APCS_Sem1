/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] arr = new int[(int)((Math.random() * 150) + 51)];
		
		int min = 1000;
		int max = 0;
		
		int items = 0;
		int sum = 0;
		
		for (int i = 0; i < arr.length - 1; i++) {
			int rand = (int)((Math.random() * 100) + 1);
			arr[i] = rand;
			if (rand > max) {
				max = rand;
			}
			if (rand < min) {
				min = rand;
			}
			items++;
			sum += rand;
		}
		
		System.out.println("Minimum: " + min);
		System.out.println("Maximum: " + max);
		System.out.println("Average: " + (sum / items));
		System.out.println("Items in array: " + items);
	}
}
