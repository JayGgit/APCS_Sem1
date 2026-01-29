/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	public BaseClass() {
		
	}
	
	public static void toStringArray(int [] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + ", ");
		}
	}
	public static int getArrayAverage(int [] arr) {
		int avg = 0;
		int count = 0;
		
		for (int i = 0; i < arr.length; i++) {
			avg += arr[i];
			count++;
		}
		
		return (avg / count);
	}
	public static int getArrayMax(int [] arr) {
		int max = 0;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}
	public static int getArrayMin(int [] arr) {
		int min = 101;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}
}

