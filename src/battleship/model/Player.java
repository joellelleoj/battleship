package battleship.model;


/**
 * \brief Repräsentation eines Spielers 
 *
 * Die Klasse modelliert einen Spieler, der einen Namen, ein Spielfeld (Grid), 
 * und einen Status für das Spiel (Anzahl der verbliebenen Schiffe und Trefferanzahl) hat.
 * @see Grid Klasse, die das Spielfeld des Spielers repräsentiert.
 */
public class Player {
	private final String name;
	private Grid grid;
	private boolean isTurn;
    private int hitCount;

    
    /**
     * \brief Konstruktor der Player-Klasse
     *
     * Erstellt einen neuen Spieler mit dem angegebenen Namen und einem leeren Spielfeld.
     * @param name Der Name des Spielers
     */
	public Player(String name) {
		this.name = name;
        this.grid = new Grid();
        this.isTurn = false;
        this.hitCount = 0;   
	}
	
	// Getters
    public String getName() { return name; }
    public Grid getGrid() { return grid; }
    public boolean isTurn() { return isTurn; }
    public int getHitCount() { return hitCount; }


    /**
     * \brief Erhöht die Trefferanzahl 
     *
     * Erhöht die Anzahl der Schiffe, die der Spieler getroffen hat
     * @post Die Trefferanzahl wird um 1 erhöht.
     */
    public void incrementHitCount() {
        hitCount++;
    }
    
    
	 /**
     * \brief Überprüft, ob der Spieler gewonnen hat
     *
     * Prüft, ob der Spieler das Spiel gewonnen hat, indem er 30 Treffer erreicht hat.
     * @return True, wenn alle Schiffe des Spielers getroffen sind, sonst False
     */
	public boolean hasWon() {
        return hitCount == 30;
    }

    
	/**
     * \brief Platziert ein Schiff des Spielers
     *
     * Ermöglicht es, ein Schiff auf dem Spielfeld des Spielers zu platzieren.
     * Es wird die Platzierung im Grid des Spielers überprüft und, falls möglich, vorgenommen.
     *
     * @param ship Das zu platzierende Schiff
     * @param startRow Die Startreihe für das Schiff
     * @param startCol Die Startspalte für das Schiff
     * @param isHorizontal True, wenn das Schiff horizontal platziert wird, sonst False
     * @return True, wenn das Schiff erfolgreich platziert wurde, sonst False
     * @post Wenn das Schiff erfolgreich platziert wird, ist es auf dem Spielfeld des Spielers sichtbar und
     *       das Schiff wird in dem Stack der Schiffsplatzierungen aufgenommen.
     */
    public boolean placeShip(Ship ship, int startRow, int startCol, boolean isHorizontal) {
        return grid.placeShip(ship, startRow, startCol, isHorizontal);
    }

    
    /**
     * \brief Entfernt das zuletzt platzierte Schiff
     *
     * Entfernt das zuletzt platzierte Schiff aus dem Spielfeld des Spielers.
     * @post Das zuletzt platzierte Schiff wird vom Spielfeld entfernt und die betroffenen Zellen werden freigegeben.
     *       Das Schiff wird aus dem Stack der Schiffsplatzierungen entfernt.
     */
    public void removeLastPlacedShip() {
        grid.removeLastPlacedShip();
    }

}

    