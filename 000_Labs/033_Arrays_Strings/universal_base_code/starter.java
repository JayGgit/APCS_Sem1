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

		String [] arr = new String[10];
		
		arr[0] = "O say can you see, by the dawn’s early light,";
		arr[1] = "What so proudly we hail’d at the twilight’s last gleaming,";
		arr[2] = "Whose broad stripes and bright stars through the perilous fight";
		arr[3] = "O’er the ramparts we watch’d were so gallantly streaming?";
		arr[4] = "And the rocket’s red glare, the bombs bursting in air,";
		arr[5] = "Gave proof through the night that our flag was still there,";
		arr[6] = "O say does that star-spangled banner yet wave";
		arr[7] = "O’er the land of the free and the home of the brave?";
		arr[8] = "On the shore dimly seen through the mists of the deep";
		arr[9] = "Where the foe’s haughty host in dread silence reposes,";
		
		for (int i = 0; i < 10; i++) {
			System.out.println(arr[i]);
		}
		
	}
}
