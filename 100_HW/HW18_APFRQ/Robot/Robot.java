// This file should not run.
// Write what you believe to be correct and submit that.
/*
	Author:
	Date:
*/

public class Robot{
	private int[] hall;
	private int pos;				// current position (tile number) of Robot
	private boolean facingRight; 	// true means this Robot is facing right

	// Constructor not show, assume it works as intented

	// postcondition: return true if this Robot has a wall immediately in
	//				  front of it, so that it cannot move forward;
	//				  otherwise, return false
	private boolean forwardMoveBlocked(){
		// Part A
		if (facingRight) {
			if (pos == hall.length - 1) {
				return true;
			}
		}
		else {
			if (pos == 0) {
				return true;
			}
		}
		return false;
	}

	// postcondition: one move has been made according to the
	// 				  specifications above and the state of this
	//				  Robot has been updated
	private void move(){
		// Part B
		if (hall[pos] == 0) {
			if (forwardMoveBlocked()) {
				facingRight = !facingRight;
			}
			else {
				if (facingRight) {
					pos++;
				}
				else {
					pos--;
				}
			}
		}
		else {
			hall[pos]--;
			if (hall[pos] == 0) {
				if (forwardMoveBlocked()) {
					facingRight = !facingRight;
				}
				else {
					if (facingRight) {
						pos++;
					}
					else {
						pos--;
					}
				}
			}
		}
	}

	// postcondition: no more items remain in the hallway;
	//				  returns the number of moves made
	public int clearHall(){
		// Part C
		int moves = 0;
		while (true) {
			if (hallIsClear()) {
				return moves;
			}
			else {
				move();
			}
		}
	}

	// postcondition: returns true if the hallway contains no items;
	// 				  otherwise, returns false
	private boolean hallIsClear(){
		// Implementation not shown
		// Assume this works as intended
	}
}
