package aopproject;

import java.util.ArrayList;
import java.util.List;

public class Ship {
	//Attributes:
	private int size;
	private int hitCounter; 
	private List<Object[]> coordinates; 
	private boolean isHorizontal;
	
	//Constructor:
	public Ship(int size)
	{
		this.size = size;
		this.hitCounter = 0;
		this.coordinates = new ArrayList<>();
		this.isHorizontal = true;
	}
	//Methods:
	
	//Check if ship has sunk
	public boolean checkIfSunk()
	{
		return hitCounter >= size;
	}
	
	//Increase the number of hits that a ship takes
	public void hit()
	{
		hitCounter++;
	}
	
	//Rotates the ship
	public void rotate()
	{
		isHorizontal = !isHorizontal;
	}
	
	//Getters:
	public int getSize()
	{
		return size;
	}
	
	public List<Object[]> getCoordinates()
	{
		return coordinates;
	}
	
	public boolean isHorizontal()
	{
		return isHorizontal;
	}
	
	//Setters:
	public void setCoordinates(List<Object[]> coordinates)
	{
		this.coordinates = coordinates;
	}

}
