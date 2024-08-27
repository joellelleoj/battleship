package battleship.model;

/**
 * \brief Repräsentation einer Zelle auf dem Spielfeld
 *
 * Die Klasse modelliert eine Zelle auf dem Spielfeld. 
 * Jede Zelle kann besetzt, getroffen, markiert und mit einem Schiff verknüpft sein.
 *
 * @see Ship Klasse, die das Schiff repräsentiert, das eine Zelle besetzen kann.
 */
public class Cell {
	private int row;
	private int col; 
	private boolean isOccupied;
	private boolean isHit;
	private boolean isMarked;
	private Ship ship;
	
	/**
     * \brief Standardkonstruktor der Cell-Klasse
     *
     * Erstellt eine leere Zelle ohne Position (Row und Col) und ohne zugehöriges Schiff.
     */
	public Cell() {
		this.isOccupied = false;
		this.isHit = false;
		this.ship = null;
	}
	
	/**
     * \brief Konstruktor der Cell-Klasse mit Position
     *
     * Erstellt eine Zelle mit einer bestimmten Position (Row und Col), ohne zugehöriges Schiff.
     *
     * @param row Die Zeilenposition der Zelle
     * @param col Die Spaltenposition der Zelle
     */
	public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.isOccupied = false;
        this.isHit = false;
        this.ship = null;
        this.isMarked = false;
    }

	 /**
     * \brief Zugriff auf die Zeilenposition
     *
     * @return Die Zeilenposition der Zelle
     */
	public int getRow() {
		return row;
	}
	
	 /**
     * \brief Zugriff auf die Spaltenposition 
     *
     * @return Die Spaltenposition der Zelle
     */
	public int getCol() {
		return col;
	}
	
	   /**
     * \brief Überprüft, ob die Zelle besetzt ist
     *
     * @return True, wenn die Zelle von einem Schiff besetzt ist, sonst False
     */
	public boolean isOccupied() {
		return isOccupied;
	}
	
	 /**
     * \brief Setzt den Besetzungsstatus der Zelle
     *
     * @param isOccupied True, wenn die Zelle als besetzt markiert werden soll, sonst False
     */
	public void setOccupied(boolean isOccupied) {
		this.isOccupied = isOccupied;
	}
	
	 /**
     * \brief Überprüft, ob die Zelle getroffen wurde
     *
     * @return True, wenn die Zelle getroffen wurde, sonst False
     */
	public boolean isHit() {
		return isHit;
	}
	
	  /**
     * \brief Markiert die Zelle als getroffen
     *
     * Markiert die Zelle als getroffen und, wenn ein Schiff vorhanden ist, 
     * erhöht die Trefferanzahl des Schiffs.
     */
	public void hit() {
		this.isHit = true;
		if (ship != null) {
			ship.hit();
		}
    }
	
	/**
     * \brief Setzt den Trefferstatus der Zelle
     *
     * @param isHit True, wenn die Zelle als getroffen markiert werden soll, sonst False
     */
	public void setHit(boolean isHit) {
        this.isHit = isHit;
    }

	 /**
     * \brief Verknüpft ein Schiff mit dieser Zelle
     *
     * Setzt das Schiff, das diese Zelle belegt, und markiert die Zelle als besetzt.
     *
     * @param ship Das Schiff, das die Zelle besetzt
     */
	public void setShip(Ship ship) {
		this.ship = ship;
		this.isOccupied = true;
	}
	
    /**
     * \brief Gibt das Schiff zurück, das diese Zelle besetzt
     *
     * @return Das Schiff, das die Zelle besetzt, oder null, wenn kein Schiff vorhanden ist
     */
	public Ship getShip() {
		return ship;
	}
	
	 /**
     * \brief Überprüft, ob ein Schiff in dieser Zelle vorhanden ist
     *
     * @return True, wenn die Zelle von einem Schiff besetzt ist, sonst False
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
        Cell clonedCell = new Cell();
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

    /**
     * \brief Setzt den Markierungsstatus der Zelle
     *
     * @param isMarked True, wenn die Zelle als markiert markiert werden soll, sonst False
     */
    public void setMarked(boolean isMarked) {
        this.isMarked = isMarked;
    }

	
}
