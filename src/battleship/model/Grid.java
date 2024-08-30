package battleship.model;

import java.util.Stack;

/**
 * \brief Repräsentation des Spielfelds im Spiel
 *
 * Die Klasse modelliert das Spielfeld, das aus einem 10x10-Gitter von Zellen besteht.
 * Sie ermöglicht das Platzieren von Schiffen und das Entfernen der letzten Platzierung.
 * @see Cell Klasse, die die einzelnen Zellen des Spielfelds repräsentiert.
 * @see Ship Klasse, die die Schiffe repräsentiert, die auf dem Spielfeld platziert werden.
 */
public class Grid {
	private Cell[][] cells = new Cell[10][10];
    private final Stack<Ship> shipPlacementHistory;
	
    
	 /**
     * \brief Konstruktor der Grid-Klasse
     *
     * Initialisiert das Spielfeld mit einem 10x10-Gitter von Zellen.
     * Jedes Feld wird als eigenständige Instanz von Cell initialisiert.
     * Außerdem wird ein Stack für die platzierten Schiffe erstellt.
     */
	public Grid() {
        shipPlacementHistory = new Stack<>();
		for (int row = 0; row < 10; row++) {
			for (int col = 0; col < 10; col++) {
				cells[row][col] = new Cell(row, col);
			}
        }
    }

	
	/**
     * \brief Gibt die Zelle an der angegebenen Position zurück
     *
     * Liefert die Zelle im 10x10-Gitter an der angegebenen Zeile und Spalte zurück.
     * @param row Die Zeilenposition der Zelle
     * @param col Die Spaltenposition der Zelle
     * @return Die Zelle an der angegebenen Position
     */
	public Cell getCell(int row, int col) {
        return cells[row][col];
    }
	
	
	/**
     * \brief Platziert ein Schiff auf dem Spielfeld
     *
     * Platziert ein Schiff auf dem Gitter, wenn der Platz dafür frei ist. 
     * Das Schiff wird entweder horizontal oder vertikal angeordnet.
     * 
     * @param ship Das zu platzierende Schiff
     * @param startRow Die Startreihe für das Schiff
     * @param startCol Die Startspalte für das Schiff
     * @param isHorizontal True, wenn das Schiff horizontal platziert wird, sonst False
     * @return True, wenn das Schiff erfolgreich platziert wurde, sonst False
     * @post Das Schiff wird auf dem Gitter platziert, wenn der Platz frei ist und
     * 		 in den Stack aufgenommen. Sonnst bleibt der Zustand des Gitters unverändert.
     */
	public boolean placeShip(Ship ship, int startRow, int startCol, boolean isHorizontal) {
        if (canPlaceShip(ship.getSize(), startRow, startCol, isHorizontal)) {
            for (int i = 0; i < ship.getSize(); i++) {
                if (isHorizontal) {
                    cells[startRow][startCol + i].setShip(ship);
                } else {
                    cells[startRow + i][startCol].setShip(ship);
                }
            }
            ship.setPosition(startRow, startCol, isHorizontal);
            shipPlacementHistory.push(ship);
            return true;
        }
        return false;
    }

  
	/**
     * \brief Entfernt das zuletzt platzierte Schiff
     *
     * Entfernt das zuletzt platzierte Schiff vom Spielfeld und 
     * setzt die Zellen, die das Schiff belegte, wieder auf den unbesetzten Zustand.
     * @post Das zuletzt platzierte Schiff wird vom Spielfeld und Stack entfernt 
     * 		 und die Zellen werden freigegeben. 
     */
	public void removeLastPlacedShip() {
        if (!shipPlacementHistory.isEmpty()) {
            Ship lastShip = shipPlacementHistory.pop();
            for (int i = 0; i < lastShip.getSize(); i++) {
                int row = lastShip.isHorizontal() ? lastShip.getStartRow() : lastShip.getStartRow() + i;
                int col = lastShip.isHorizontal() ? lastShip.getStartCol() + i : lastShip.getStartCol();
                cells[row][col].setShip(null);
            }
        }
    }
	
	
	/**
     * \brief Überprüft, ob ein Schiff platziert werden kann
     *
     * Diese Methode prüft, ob an der angegebenen Startposition und in der angegebenen Richtung genügend Platz ist, 
     * um ein Schiff der angegebenen Größe zu platzieren.
     *
     * @param size Die Größe des zu platzierenden Schiffs
     * @param startRow Die Startreihe für das Schiff
     * @param startCol Die Startspalte für das Schiff
     * @param isHorizontal True, wenn das Schiff horizontal platziert wird, sonst False
     * @return True, wenn das Schiff platziert werden kann, sonst False
     * @pre Die Zellen müssen innerhalb der Gittergrenzen liegen und die umliegenden Zellen frei sein
     * @post Liefert True zurück, wenn der Platz für das Schiff verfügbar ist
     */
	private boolean canPlaceShip(int size, int startRow, int startCol, boolean isHorizontal) {
        if (isHorizontal) {
            if (startCol + size > 10) return false;
            for (int i = 0; i < size; i++) {
                if (!cells[startRow][startCol + i].isAvailableForPlacement(cells)) return false;
            }
        } else {
            if (startRow + size > 10) return false;
            for (int i = 0; i < size; i++) {
                if (!cells[startRow + i][startCol].isAvailableForPlacement(cells)) return false;
            }
        }
        return true;
    }
}