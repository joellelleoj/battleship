package aopprojecttest.model;

import java.util.ArrayList;
import java.util.List;

public class Ship { 		
	private int size;
	private int hitCounter;
	private List<Cell> occupiedCells;
	
	public Ship(int size) {
        this.size = size;
        this.hitCounter = 0;
        this.occupiedCells = new ArrayList<>();
	}

    public int getSize() {
        return size;
    }

    public void hit() {
        hitCounter++;
        System.out.println("Ship hit! Current hit count: " + hitCounter + "/" + size);
    }

    public boolean isSunk() {
        return hitCounter >= size;
    }
    
    public List<Cell> getOccupiedCells() {
        return occupiedCells;
    }

    public void occupyCell(Cell cell) {
        occupiedCells.add(cell);
    }
    
    public void setOccupiedCells(int[][] coordinates) {
        for (int[] coord : coordinates) {
            occupiedCells.add(new Cell(coord[0], coord[1]));
        }
    }
}