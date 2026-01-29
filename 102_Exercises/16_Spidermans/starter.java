/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Spiderman first = new Spiderman("Tobey Maguire");
		first.setAge(48);
		first.setVillain("Green Goblin");
		Spiderman second = new Spiderman(40);
		second.setActor("Andrew Garfield");
		second.setVillain("Electro");
		Spiderman third = new Spiderman("Tom Holland", 27, "The Vulture");
		Spiderman fourth = new Spiderman("Mystery Spiderman", 67);
		fourth.setVillain("Skill");
		
	}
}
