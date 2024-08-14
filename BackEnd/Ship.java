package aopproject;

import java.util.List;

public class Ship {
	//Attributes:
	int size;
	int hitCounter; 
	List<Cell> coordinates; 
	boolean isSunk = false;
	boolean isHorizontal = true;
	
	//Methods:
	
	//Check if ship has sunk
	public boolean checkIfSunk()
	{
		//if all cells of the ship has been hit, then it sinks
		if (size == hitCounter)
		{
			isSunk = true;
			return isSunk;
		}
		return isSunk; 
	}
	
	void rotateShip()
	{
		isHorizontal = !isHorizontal;
	}
	
}
