package aopprojecttest.model;

public class Grid {
	private Cell[][] cells;
	private boolean allShipsSunk;

	public Grid() {
		cells = new Cell[10][10];
		for (int row = 0; row < 10; row++) {
			for (int col = 0; col < 10; col++) {
				cells[row][col] = new Cell();
			}
		}	
		allShipsSunk = false;
	}
	
	
	public Cell getCell(int row, int col) {
		if (row >= 0 && row < 10 && col >= 0 && col < 10) {
            return cells[row][col];
        } else {
            return null; // Or throw an exception if out of bounds
        }
    }

	
	
	 public boolean placeShip(Ship ship, int startRow, int startCol, boolean isHorizontal) {
	        if (canPlaceShip(ship.getSize(), startRow, startCol, isHorizontal)) {
	            for (int i = 0; i < ship.getSize(); i++) {
	                if (isHorizontal) {
	                    cells[startRow][startCol + i].setShip(ship);
	                } else {
	                    cells[startRow + i][startCol].setShip(ship);
	                }
	            }
	            return true;
	        }
	        return false;
	    }

	
	public boolean canPlaceShip(int startRow, int startCol, int size, boolean isHorizontal) {
		if (isHorizontal) {
			if (startCol + size > 10) return false;
			for (int i = 0; i < size; i++) {
				if(!isCellAvailable(startRow, startCol + i)) return false;
			}
		} else {
			if (startRow + size > 10) return false;
			for (int i = 0; i < size; i++) {
				if (!isCellAvailable(startRow + i, startCol)) return false;
			}
		}
		return true;
	}
	
	private boolean isCellAvailable(int row, int col) {
		if (cells[row][col].isOccupied()) return false;
		
		for (int i = -1; i <= 1; i++) {
			for (int j = -1; j <= 1; j++) {
				int checkRow = row + i;
				int checkCol = col + j;
				if (cells[checkRow][checkCol].isOccupied() && isWithinBounds(checkRow, checkCol)) {
					return false;
				}
			}
		}
		return true;
	}
	
	private boolean isWithinBounds(int row, int col) {
		return row >= 0 && row < 10 && col >+ 0 && col < 10;
	}
	

	public boolean hitCell(int row, int col) {
		Cell cell = cells[row][col];
		if (!cell.isHit()) {
			cell.hit();
			if (cell.hasShip() && cell.getShip().isSunk()) {
	               checkAllShipsSunk();
				}
				return true;
			}
			return false;
		}

    public Grid cloneGrid() {
        Grid clonedGrid = new Grid();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                clonedGrid.cells[i][j] = cells[i][j].cloneCell();
            }
        }
        return clonedGrid;
    }
	
	private void checkAllShipsSunk() {
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if (cells[row][col].hasShip() && !cells[row][col].getShip().isSunk()) {
                    allShipsSunk = false;
                    return;
                }
            }
        }
        allShipsSunk = true;
    }

    public boolean allShipsSunk() {
        return allShipsSunk;
    }
    
    public void removeShip(Ship ship) {
        for (Cell cell : ship.getOccupiedCells()) {
            cell.removeShip();
        }
    }
    
    public int getTotalShipCells() {
        int count = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (cells[i][j].isOccupied()) {
                    count++;
                }
            }
        }
        return count;
    }
}