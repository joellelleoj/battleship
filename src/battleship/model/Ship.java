package battleship.model;

import java.util.ArrayList;
import java.util.List;

/**
 * \brief Repräsentation eines Schiffs 
 *
 * Die Klasse modelliert ein Schiff mit einer bestimmten Größe, das auf dem Spielfeld platziert wird.
 * Sie verfolgt die Anzahl der Treffer, die das Schiff erhalten hat, und die Zellen, die das Schiff belegt.
 *
 * @see Cell Klasse, die die Zellen auf dem Spielfeld repräsentiert.
 */
public class Ship { 		
	private int size;
	private int hitCounter;
	private List<Cell> occupiedCells;
	

    /**
     * \brief Konstruktor der Ship-Klasse
     *
     * Erstellt ein neues Schiff mit der angegebenen Größe.
     * 
     * @param size Die Größe des Schiffs, d.h. die Anzahl der Zellen, die es belegt
     */
	public Ship(int size) {
        this.size = size;
        this.hitCounter = 0;
        this.occupiedCells = new ArrayList<>();
	}

	 /**
     * \brief Gibt die Größe des Schiffs zurück
     *
     * @return Die Anzahl der Zellen, die das Schiff belegt
     */
    public int getSize() {
        return size;
    }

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
        return hitCounter >= size;
    }
    
    /**
     * \brief Gibt die vom Schiff belegten Zellen zurück
     *
     * @return Eine Liste der Zellen, die vom Schiff belegt werden
     */
    public List<Cell> getOccupiedCells() {
        return occupiedCells;
    }

    /**
     * \brief Markiert eine Zelle als vom Schiff belegt
     *
     * Fügt eine Zelle zur Liste der vom Schiff belegten Zellen hinzu.
     *
     * @param cell Die Zelle, die vom Schiff belegt wird
     */
    public void occupyCell(Cell cell) {
        occupiedCells.add(cell);
    }
    
    /**
     * \brief Setzt die belegten Zellen des Schiffs
     *
     * Die Methode erstellt Zellen basierend auf gegebenen Koordinaten und markiert sie als vom Schiff belegt.
     *
     * @param coordinates Ein zweidimensionales Array, das die Koordinaten der vom Schiff belegten Zellen enthält
     */
    public void setOccupiedCells(int[][] coordinates) {
        for (int[] coord : coordinates) {
            occupiedCells.add(new Cell(coord[0], coord[1]));
        }
    }
}