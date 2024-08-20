package aopprojecttest.model;

public class Cell {
	
	private int row; // 1-10
	private int col; // A-J
	private boolean isOccupied;
	private boolean isHit;
	private boolean isMarked;
	private Ship ship;
	
	
	public Cell() {
	
		this.isOccupied = false;
		this.isHit = false;
		this.ship = null;
	}
	
	public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.isOccupied = false;
        this.isHit = false;
        this.ship = null;
        this.isMarked = false;
    }

	public int getRow() {
		return row;
	}
	
	public int getCol() {
		return col;
	}
	
	public boolean isOccupied() {
		return isOccupied;
	}
	
	public void setOccupied(boolean isOccupied) {
		this.isOccupied = isOccupied;
	}
	
	public boolean isHit() {
		return isHit;
	}
	
	public void hit() {
		this.isHit = true;
		if (ship != null) {
			ship.hit();
		}
    }
	
	public void setHit(boolean isHit) {
        this.isHit = isHit;
    }

	public void setShip(Ship ship) {
		this.ship = ship;
		this.isOccupied = true;
	}
	
	public Ship getShip() {
		return ship;
	}
	
	public boolean hasShip() {
		return ship != null;
	}

	public void removeShip() {
		return ;
	}
	
	public Cell cloneCell() {
        Cell clonedCell = new Cell();
        clonedCell.isOccupied = this.isOccupied;
        clonedCell.isHit = this.isHit;
        return clonedCell;
    }
	
	public boolean isMarked() {
        return isMarked;
    }

    public void setMarked(boolean isMarked) {
        this.isMarked = isMarked;
    }

	
}
