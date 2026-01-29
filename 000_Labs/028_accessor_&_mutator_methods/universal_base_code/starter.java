/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BankAccount first = new BankAccount();
		BankAccount second = new BankAccount("Somebody");
		BankAccount third = new BankAccount("Another Person", 67);
		
		first.checkBalance();
		second.checkBalance();
		third.checkBalance();
		
		first.displayAccountInfo();
		second.displayAccountInfo();
		third.displayAccountInfo();
	}
}
