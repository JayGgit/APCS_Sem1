/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		
		Scanner sc = new Scanner(System.in);


		ArrayList<String> cookies = new ArrayList<String>();
		
		System.out.print("How many cookies?: ");
		int cookiesIn = sc.nextInt();
		
		for (int i = 0; i < cookiesIn; i++) {
			cookies.add("Cookie");
		}
		
		for (int i = 0; i < cookiesIn; i++) {
			System.out.println(cookies.get(i));
		}
	}
}
