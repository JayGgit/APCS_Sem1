/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		 int [] arr1 = new int[1001];
		 int [] arr2 = new int[1001];
		 
		 int x = 0;
		 while (x < 1001) {
		 	arr1[x] = (x + 1) * 3;
		 	System.out.println(arr1[x]);
		 	x++;
		 }
		 
		 int y = 0;
		 while (y < 1001) {
		 	arr2[y] = 1000 - y;
		 	System.out.println(arr2[y]);
		 	y++;
		 }
	}
}
