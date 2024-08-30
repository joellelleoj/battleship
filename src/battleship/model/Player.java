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
	private final String name;
	private Grid grid;
	private boolean isTurn;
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
        this.hitCount = 0;   
	}
	
	// Getters
    public String getName() { return name; }
    public Grid getGrid() { return grid; }
    public int getHitCount() { return hitCount; }
    public boolean isTurn() { return isTurn; }
	
	


	 /**
     * \brief Überprüft, ob der Spieler das Spiel verloren hat
     *
     * @return True, wenn alle Schiffe des Spielers gesunken sind, sonst False
     */
	public boolean hasWon() {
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
    
    public boolean placeShip(Ship ship, int startRow, int startCol, boolean isHorizontal) {
        return grid.placeShip(ship, startRow, startCol, isHorizontal);
    }

    public void removeLastPlacedShip() {
        grid.removeLastPlacedShip();
    }
}

    