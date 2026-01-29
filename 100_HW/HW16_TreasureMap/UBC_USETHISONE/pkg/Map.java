package pkg;
import java.util.Scanner;
import java.util.Random;


public class Map {
	int [][] map;		// 2D Array as a visual representation of the map
	int treasureX;		// Hidden treasure location X coordinate
	int treasureY;		// Hidden treasure location Y coordinate
	int posX;			// Current X position of the player
	int posY;			// Current Y position of the player

	/*
		Initialize the 2D array map with row and column lengths.
		Initialize starting location as 0,0 including the starting map value of 2 for current location.
		Call generateTreasure to create a treasure location.
	*/
	public Map(int row, int column){
		map = new int[row][column];
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				map[i][j] = 0;
			}
		}
		this.generateTreasure();
		posX = 0;
		posY = 0;
		map[0][0] = 2;
	}

	/*
		Generate and X and Y coordinate of the treasure given the size of the map
	*/
	public void generateTreasure(){
		treasureX = (int)(Math.random() * map[0].length);
		treasureY = (int)(Math.random() * map.length);
	}

	/*
		The position of the player is changed depending on a command given.
		This method should also change map values to indicate where the player is.
		Add 2 if the player is in the current location. (should also update old positons)

		Integer paramter m for move represents the below commands:
		1 - up
		2 - down
		3 - left
		4 - right
		5 - left up
		6 - right up
		7 - left down
		8 - right down

		Returns true if the player location was moved correctly
		Returns false if the player choose an invalid location
	*/
	public boolean move(int m){
		int tempX = posX;
		int tempY = posY;
		
		if (m == 1) {
			tempY--;
		}
		if (m == 2) {
			tempY++;
		}
		if (m == 3) {
			tempX--;
		}
		if (m == 4) {
			tempX++;
		}
		if (m == 5) {
			tempX--;
			tempY--;
		}
		if (m == 6) {
			tempX++;
			tempY--;
		}
		if (m == 7) {
			tempX--;
			tempY++;
		}
		if (m == 8) {
			tempX++;
			tempY++;
		}
		
		if (tempX < 0 || tempX > map[0].length - 1) {
			this.printMap();
			return false;
		}
		if (tempY < 0 || tempY > map.length - 1) {
			this.printMap();
			return false;
		}
		if (map[posY][posX] == 3) {
			map[posY][posX] = 1;
		}
		else {
			map[posY][posX] = 0;
		}
		if (map[tempY][tempX] == 1) {
			map[tempY][tempX] = 3;
		}
		else {
			map[tempY][tempX] = 2;
		}
		posX = tempX;
		posY = tempY;
		
		this.printMap();
		
		return true;
	}

	/*
		Given 2 integer parameters, check validity of location and move the current positon.
		This method should also change map values to indicate where the player is.
		Add 2 if the player is in the current location. (should also update old positons)

		Returns true if the player location was moved correctly
		Returns false if the player choose an invalid location
	*/
	public boolean move(int row, int col){
		if (row < 0 || col > map[0].length - 1) {
			this.printMap();
			return false;
		}
		if (col < 0 || row > map.length - 1) {
			this.printMap();
			return false;
		}
		if (map[posY][posX] == 3) {
			map[posY][posX] = 1;
		}
		else {
			map[posY][posX] = 0;
		}
		if (map[row][col] == 1) {
			map[row][col] = 3;
		}
		else {
			map[row][col] = 2;
		}
		posX = col;
		posY = row;
		this.printMap();
		return true;	// Dummy value to make work
	}

	/*
		This method checks for treasure!
		Check the current position of the player
		Adding 1 indicates that the spot has been searched for treasure.
			Only check unchecked spots.
		Returns true if treasure was found, false otherwise.
	*/
	public boolean dig(){
		if (posX == treasureX && posY == treasureY) {
			map[posY][posX] = 5;
			this.printMap();
			return true;
		}
		map[posY][posX] = 3;
		this.printMap();
		return false;
	}

	/*
		This method prints the location of the treasure.
		Set the map value of the treasure to 7 (7 is the lucky number!)
		Print where the treasure was
		Call printMap()
	*/
	public void printTreasureLoc(){
		System.out.println("The treasure was at " + treasureY + ", " + treasureX);
	}

	/*
		Print the entire map of the 2D array.
	*/
	public void printMap(){
		for (int i = 0; i < map.length; i++) {
			for (int j = 0; j < map[0].length; j++) {
				System.out.print(map[i][j] + " ");
			}
			System.out.println("");
		}
	}

}
