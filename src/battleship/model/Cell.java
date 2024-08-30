package battleship.model;

/**
 * \brief Repräsentation einer Zelle auf dem Spielfeld
 *
 * Die Klasse modelliert eine Zelle auf dem Spielfeld. 
 * Jede Zelle kann von einem Schiff besetzt sein, 
 * von einem Gegner getroffen sein oder markiert sein.
 *
 * @see Ship Klasse, die das Schiff repräsentiert, das eine Zelle besetzen kann.
 */
public class Cell {
	private final int row;
	private final int col; 
    private boolean isHit = false;
    private boolean isMarked = false;
    private Ship ship = null;
    
	/**
     * \brief Konstruktor der Cell-Klasse
     *
     * Erstellt eine Zelle mit einer bestimmten Position, ohne zugehöriges Schiff.
     *
     * @param row Die Zeilenposition der Zelle
     * @param col Die Spaltenposition der Zelle
     */
	public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

	// Getters
  
    public boolean isHit() { return isHit; }
    public boolean isMarked() { return isMarked; }
    public boolean hasShip() { return ship != null; }
    public Ship getShip() { return ship; }
    

	 /**
     * \brief Verknüpft ein Schiff mit dieser Zelle
     *
     * Setzt das Schiff, das diese Zelle belegt, und markiert die Zelle als besetzt.
     *
     * @param ship Das Schiff, das die Zelle besetzt
     */
	public void setShip(Ship ship) {
		this.ship = ship;
		hasShip();
	}
	
	
	/**
     * \brief Markiert die Zelle als getroffen
     *
     * Markiert die Zelle als getroffen und, wenn ein Schiff vorhanden ist, 
     * erhöht die Trefferanzahl des Schiffs.
     */
	public boolean hasShip() {
		return ship != null;
	}

	  /**
     * \brief Entfernt das Schiff aus der Zelle
     *
     * Setzt das Schiff in der Zelle auf null und markiert die Zelle als unbesetzt.
     */
	public void removeShip() {
		return ;
	}
	
	   /**
     * \brief Klont die Zelle
     *
     * Erstellt eine Kopie dieser Zelle.
     *
     * @return Eine neue Zelle, die eine Kopie dieser Zelle darstellt
     */
	public Cell cloneCell() {
        Cell clonedCell = new Cell(this.row, this.col);
        clonedCell.isOccupied = this.isOccupied;
        clonedCell.isHit = this.isHit;
        return clonedCell;
    }
	
	 /**
     * \brief Überprüft, ob die Zelle markiert ist
     *
     * @return True, wenn die Zelle markiert ist, sonst False
     */
	public boolean isMarked() {
        return isMarked;
    }
	 public void removeShip() {
	        this.ship = null;
	    }// really needed

    /**
     * \brief Setzt den Markierungsstatus der Zelle
     *
     * @param isMarked True, wenn die Zelle als markiert markiert werden soll, sonst False
     */
    public void setMarked(boolean isMarked) {
        this.isMarked = isMarked;
    }

    public boolean isAvailableForPlacement(Cell[][] grid) {
        if (hasShip()) return false;
        return isSurroundingAreaClear(grid);
    }

    private boolean isSurroundingAreaClear(Cell[][] grid) {
        int[] directions = {-1, 0, 1};
        for (int i : directions) {
            for (int j : directions) {
                int newRow = row + i;
                int newCol = col + j;
                if (isWithinBounds(newRow, newCol, grid.length) && grid[newRow][newCol].hasShip()) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isWithinBounds(int row, int col, int gridSize) {
        return row >= 0 && row < gridSize && col >= 0 && col < gridSize;
    }
}
