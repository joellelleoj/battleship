package battleship.model;


/**
 * \brief Repräsentation eines Spielers 
 *
 * Die Klasse modelliert einen Spieler, der einen Namen, ein Spielfeld (Grid), 
 * und einen Status für das Spiel (Anzahl der verbliebenen Schiffe und Trefferanzahl) hat.
 *
 * @see Grid Klasse, die das Spielfeld des Spielers repräsentiert.
 */
public class Player {
	private String name;
	private Grid grid;
    private Grid savedGrid;
	private boolean isTurn;
	private int shipsLeft;
    private int hitCount;

    /**
     * \brief Konstruktor der Player-Klasse
     *
     * Erstellt einen neuen Spieler mit dem angegebenen Namen und einem leeren Spielfeld.
     *
     * @param name Der Name des Spielers
     */
	public Player(String name) {
		this.name = name;
        this.grid = new Grid();
        this.isTurn = false;
        this.shipsLeft = 10;
        this.hitCount = 0;   
	}
	
	/**
     * \brief Gibt den Namen des Spielers zurück
     *
     * @return Der Name des Spielers
     */
	public String getName() {
		return name;
	}
	
	 /**
     * \brief Gibt das aktuelle Spielfeld des Spielers zurück
     *
     * @return Das Spielfeld (Grid) des Spielers
     * @see Grid
     */
	public Grid getGrid() {
		return grid;
	}
	
	 /**
     * \brief Speichert das aktuelle Spielfeld des Spielers
     *
     * Erstellt eine Kopie des aktuellen Spielfelds, um es später wiederherstellen zu können.
     */
	public void saveGrid() {
        this.savedGrid = grid.cloneGrid(); 
    }
	
	 /**
     * \brief Gibt das gespeicherte Spielfeld des Spielers zurück
     *
     * @return Das gespeicherte Spielfeld (Grid) des Spielers
     * @see Grid
     */
	public Grid getSavedGrid() {
        return savedGrid;
    }
	
	 /**
     * \brief Setzt das Spielfeld des Spielers zurück
     *
     * Erstellt ein neues, leeres Spielfeld und setzt das aktuelle Spielfeld des Spielers zurück.
     */
	public void resetGrid() {
        this.grid = new Grid();
    }
	
	/**
     * \brief Gibt die Anzahl der verbliebenen Schiffe des Spielers zurück
     *
     * @return Die Anzahl der Schiffe, die der Spieler noch hat
     */
	public int getShipsLeft() {
		return shipsLeft;
	}
	
	 /**
     * \brief Verringert die Anzahl der verbliebenen Schiffe des Spielers
     *
     * Verringert die Anzahl der Schiffe, die der Spieler noch hat, um eins.
     */
	public void decrementShipsLet() {
		shipsLeft--;
	}

	 /**
     * \brief Überprüft, ob der Spieler das Spiel verloren hat
     *
     * @return True, wenn alle Schiffe des Spielers gesunken sind, sonst False
     */
    public boolean hasLost() {
        return grid.allShipsSunk();
    }

    /**
     * \brief Überprüft, ob der Spieler an der Reihe ist
     *
     * @return True, wenn der Spieler an der Reihe ist, sonst False
     */
    public boolean isTurn() {
        return isTurn;
    }

    /**
     * \brief Setzt den Zugstatus des Spielers
     *
     * Setzt, ob der Spieler an der Reihe ist oder nicht.
     *
     * @param isTurn True, wenn der Spieler an der Reihe ist, sonst False
     */
    public void setTurn(boolean isTurn) {
        this.isTurn = isTurn;
    }
    
    /**
     * \brief Überprüft, ob alle Schiffe des Spielers gesunken sind
     *
     * @return True, wenn die Trefferanzahl gleich der maximalen Anzahl an Trefferpunkten (30) ist, sonst False
     */
    public boolean hasAllShipsSunk() {
        return hitCount == 30;
    }


    /**
     * \brief Erhöht die Trefferanzahl des Spielers
     *
     * Erhöht die Anzahl der Treffer, die der Spieler erzielt hat, um eins.
     */
    public void incrementHitCount() {
        hitCount++;
    }

    /**
     * \brief Gibt die Anzahl der Treffer des Spielers zurück
     *
     * @return Die Anzahl der Treffer, die der Spieler erzielt hat
     */
    public int getHitCount() {
        return hitCount;
    }
}