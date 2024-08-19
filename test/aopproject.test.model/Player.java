package aopprojecttest.model;

public class Player {
	private String name;
	private Grid grid;
    private Grid savedGrid;
	private boolean isTurn;
	private int shipsLeft;
    private int hitCount;
	
	public Player(String name) {
		this.name = name;
        this.grid = new Grid();
        this.isTurn = false;
        this.shipsLeft = 10;
        this.hitCount = 0;
	}

	public String getName() {
		return name;
	}
	
	public Grid getGrid() {
		return grid;
	}
	
	public void saveGrid() {
        this.savedGrid = grid.cloneGrid(); // Clone the grid to save the current state
    }
	
	public Grid getSavedGrid() {
        return savedGrid;
    }
	
	public void resetGrid() {
        this.grid = new Grid();
    }
	
	public int getShipsLeft() {
		return shipsLeft;
	}
	
	public void decrementShipsLet() {
		shipsLeft--;
	}

    public boolean hasLost() {
        return grid.allShipsSunk(); 	// or return shipsLeft == 0;
    }

    public boolean isTurn() {
        return isTurn;
    }

    public void setTurn(boolean isTurn) {
        this.isTurn = isTurn;
    }
    
    public boolean hasAllShipsSunk() {
        return hitCount == grid.getTotalShipCells();
    }

    public void incrementHitCount() {
        hitCount++;
    }

    public int getHitCount() {
        return hitCount;
    }
}