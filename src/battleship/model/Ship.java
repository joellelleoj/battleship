package battleship.model;


/**
 * \brief Repräsentation eines Schiffs 
 *
 * Die Klasse modelliert ein Schiff mit einer bestimmten Größe, das auf dem Spielfeld platziert wird.
 * Sie verfolgt die Anzahl der Treffer, die das Schiff erhalten hat, und die Zellen, die das Schiff belegt.
 *
 * @see Cell Klasse, die die Zellen auf dem Spielfeld repräsentiert.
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
     * Erstellt ein neues Schiff mit der angegebenen Größe.
     * 
     * @param size Die Größe des Schiffs, d.h. die Anzahl der Zellen, die es belegt
     */
	public Ship(int size) {
        this.size = size;
     
	}

	// Getters
    public int getSize() { return size; }

    /**
     * \brief Erhöht den Trefferzähler des Schiffs
     *
     * Die Methode wird aufgerufen, wenn das Schiff getroffen wird, und erhöht den Trefferzähler um 1.
     */
    public void hit() {
        hitCounter++;
    }

    /**
     * \brief Überprüft, ob das Schiff gesunken ist
     *
     * @return True, wenn das Schiff gesunken ist (d.h. der Trefferzähler gleich oder größer der Schiffsgröße ist), sonst False
     */
    public boolean isSunk() {
        return hitCounter == size;
    }
    
    public int getStartRow() {
        return startRow;
    }

    public int getStartCol() {
        return startCol;
    }

    public boolean isHorizontal() {
        return isHorizontal;
    }

    public void setPosition(int startRow, int startCol, boolean isHorizontal) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.isHorizontal = isHorizontal;
    }

    }
    

    
