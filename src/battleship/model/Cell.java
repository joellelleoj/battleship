package battleship.model;

/**
 * \brief Repräsentation einer Zelle auf dem Spielfeld
 *
 * Die Klasse modelliert eine Zelle auf dem Spielfeld. 
 * Jede Zelle kann von einem Schiff besetzt sein, von einem Gegner getroffen sein oder markiert sein.
 * Die Zelle überprüft auch, ob sie für die Platzierung eines Schiffs geeignet ist.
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
    public Ship getShip() { return ship; }  
    
    
    /**
     * \brief Überprüft, ob die Zelle von einem Schiff besetzt ist
     *
     * @return True, wenn die Zelle ein Schiff enthält, sonst False
     */
    public boolean hasShip() { 
    	return ship != null; 
    }

    
	 /**
     * \brief Verknüpft ein Schiff mit dieser Zelle
     *
     * Setzt das Schiff, das diese Zelle belegt, und kennzeichnet die Zelle als besetzt.
     * @param ship Das Schiff, das die Zelle besetzt
     */
	public void setShip(Ship ship) {
		this.ship = ship;
		hasShip();
	}
	
	
	/**
     * \brief Setzt den Markierungsstatus der Zelle
     *
     * Kennzeichnet die Zelle als markiert oder hebt die Markierung auf.
     * @param isMarked True, wenn die Zelle als markiert gekennzeichnet werden soll, sonst False
     */
    public void setMarked(boolean isMarked) {
        this.isMarked = isMarked;
    }
    
    
	/**
     * \brief Markiert die Zelle als getroffen
     *
     * Markiert die Zelle als getroffen 
     * und erhöht die Trefferanzahl des Schiffs, falls eines vorhanden ist.
     * @post Die Zelle ist nach dem Aufruf dieser Methode als getroffen gekennzeichnet.
     */
	public void hit() {
		if (!isHit) { 
            isHit = true;
            if (hasShip()) {
                ship.hit();
            }
        }
    }


	/**
     * \brief Überprüft, ob die Zelle für die Platzierung eines Schiffs verfügbar ist
     *
     * Überprüft, ob die Zelle und die umliegenden Zellen frei von Schiffen sind.
     * @param grid Das Gitter, das die Zelle und die umliegenden Zellen enthält
     * @return True, wenn die Zelle verfügbar ist, sonst False
     */
    public boolean isAvailableForPlacement(Cell[][] grid) {
        if (hasShip()) return false;
        return isSurroundingAreaClear(grid);
    }

    /**
     * \brief Überprüft, ob das umliegende Gebiet frei von Schiffen ist
     *
     * Überprüft die umliegenden Zellen, um sicherzustellen, dass keine Schiffe benachbart sind.
     * @param grid Das Gitter, das die Zellen enthält
     * @return True, wenn das umliegende Gebiet frei von Schiffen ist, sonst False
     */
    private boolean isSurroundingAreaClear(Cell[][] grid) {
        int[] directions = {-1, 0, 1};
        for (int i : directions) {
            for (int j : directions) {
                int x = row + i;
                int y = col + j;
                if (isWithinBounds(x, y, grid.length) && grid[x][y].hasShip()) {
                    return false;
                }
            }
        }
        return true;
    }

    
    /**
     * \brief Überprüft, ob eine Position innerhalb des Gitters liegt
     *
     * Stellt sicher, dass die angegebene Position innerhalb der Grenzen des Gitters liegt.
     * @param row Die Zeilenposition
     * @param col Die Spaltenposition
     * @param gridSize Die Größe des Gitters
     * @return True, wenn die Position innerhalb der Grenzen liegt, sonst False
     */
    private boolean isWithinBounds(int row, int col, int gridSize) {
        return row >= 0 && row < gridSize && col >= 0 && col < gridSize;
    }
}
