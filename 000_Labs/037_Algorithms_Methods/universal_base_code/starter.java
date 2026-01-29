/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int [] arr = new int[(int)(Math.random() * 100 + 1)];
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int)(Math.random() * 100 + 1);
		}
		
		test.toStringArray(arr);
		System.out.println("");
		System.out.println("Average: " + test.getArrayAverage(arr));
		System.out.println("Min: " + test.getArrayMin(arr));
		System.out.println("Max: " + test.getArrayMax(arr));
	}
}
