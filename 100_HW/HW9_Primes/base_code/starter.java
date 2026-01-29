/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Input a number: ");
		int input = sc.nextInt();
		printPrimes(input);
	}
	public static Boolean checkPrime(int x) {
		int i = x - 1;
		while (i > 1) {
			if (x % i == 0) {
				return false;
			}
			i--;
		}
		return true;
	}
	public static void printPrimes(int x) {
		int i = x;
		while (i > 1) {
			if(checkPrime(i)) {
				System.out.println(i);
			}
			i--;
		}
	}
}
