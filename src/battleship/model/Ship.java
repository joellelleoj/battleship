package battleship.model;

/**
 * \brief Repräsentation eines Schiffs 
 *
 * Die Klasse modelliert ein Schiff mit einer bestimmten Größe, das auf dem Spielfeld
 * platziert werden kann. Sie verfolgt die Zellen, die das Schiff belegt, die Ausrichtung 
 * der Platzierung und die Anzahl der Treffer.
 */
public class Ship { 		
	private final int size;
    private int hitCounter = 0;
    private int startRow;
    private int startCol;
    private boolean isHorizontal;

    /**
     * \brief Konstruktor der Ship-Klasse
     *
     * Erstellt ein neues Schiff-Objekt mit einer bestimmten Größe.
     * @param size Die Größe des Schiffs, d.h. die Anzahl der Zellen, die es belegt
     */
	public Ship(int size) {
        this.size = size;    
	}

	// Getters
    public int getSize() { return size; }
    public int getStartRow() { return startRow; }
    public int getStartCol() { return startCol; }
    public boolean isHorizontal() { return isHorizontal; }


    /**
     * \brief Erhöht den Trefferzähler des Schiffs
     *
     * Die Methode wird aufgerufen, wenn ein Schiff vom Gegner getroffen wird, 
     * und erhöht den Trefferzähler um 1.
     * @see isSunk()
     */
    public void hit() {
        hitCounter++;
    }

    /**
     * \brief Überprüft, ob das Schiff gesunken ist
     * 
     * Die Methode überprüt, ob der Trefferzähler gleich der Schiffgröße ist
     * @return True, wenn das Schiff gesunken ist, sonst False
     */
    public boolean isSunk() {
        return hitCounter == size;
    }
    
    /**
     * \brief Setzt die Position des Schiffs
     * 
     * Setzt die Startreihe, Startspalte und Ausrichtung des Schiffs.
     * @param startRow Die Startreihe des Schiffs
     * @param startCol Die Startspalte des Schiffs
     * @param isHorizontal Gibt an, ob das Schiff platziert wird
     */
    public void setPosition(int startRow, int startCol, boolean isHorizontal) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.isHorizontal = isHorizontal;
    }

}