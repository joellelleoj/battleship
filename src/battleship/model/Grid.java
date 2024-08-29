package battleship.model;

/**
 * \brief Repräsentation des Spielfelds im Spiel
 *
 * Diese Klasse modelliert das Spielfeld, das aus einem 10x10-Gitter von Zellen besteht.
 * Sie ermöglicht das Platzieren von Schiffen, das Markieren von Treffern und die Überprüfung, ob alle Schiffe gesunken sind.
 *
 * @see Cell Klasse, die die einzelnen Zellen des Spielfelds repräsentiert.
 * @see Ship Klasse, die die Schiffe repräsentiert, die auf dem Spielfeld platziert werden.
 */
public class Grid {
	private Cell[][] cells;
	private boolean allShipsSunk;

	 /**
     * \brief Konstruktor der Grid-Klasse
     *
     * Initialisiert das Spielfeld mit einem 10x10-Gitter von Zellen und setzt den Status "alle Schiffe gesunken" auf false.
     */
	public Grid() {
		cells = new Cell[10][10];
		for (int row = 0; row < 10; row++) {
			for (int col = 0; col < 10; col++) {
				cells[row][col] = new Cell(row, col);
			}
		}	
		allShipsSunk = false;
	}
	
	/**
     * \brief Gibt die Zelle an der angegebenen Position zurück
     *
     * @param row Die Zeilenposition der Zelle
     * @param col Die Spaltenposition der Zelle
     * @return Die Zelle an der angegebenen Position oder null, wenn die Position außerhalb des Gitters liegt
     */
	public Cell getCell(int row, int col) {
		if (row >= 0 && row < 10 && col >= 0 && col < 10) {
            return cells[row][col];
        	} else {
        	  return null;
        	}
    	}
	

	 /**
	  * \brief Markiert eine Zelle als getroffen
	  *
	  * Markiert die Zelle an der angegebenen Position als getroffen. Überprüft, ob alle Schiffe gesunken sind, falls ein Schiff getroffen wurde.
	  *
	  * @param row Die Zeilenposition der zu treffenden Zelle
	  * @param col Die Spaltenposition der zu treffenden Zelle
	  * @return True, wenn die Zelle erfolgreich getroffen wurde, sonst False
	  */
	public boolean hitCell(int row, int col) {
		Cell cell = cells[row][col];
		if (!cell.isHit()) {
			cell.hit();
			if (cell.hasShip() && cell.getShip().isSunk()) {
	               checkAllShipsSunk();
				}
				return true;
			}
			return false;
		}

	/**
     * \brief Klont das Spielfeld
     *
     * Erstellt eine Kopie des aktuellen Spielfelds.
     *
     * @return Eine Kopie des aktuellen Spielfelds
     */
     public Grid cloneGrid() {
        Grid clonedGrid = new Grid();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                clonedGrid.cells[i][j] = cells[i][j].cloneCell();
            }
        }
        return clonedGrid;
    }
	
    /**
     * \brief Überprüft, ob alle Schiffe gesunken sind
     *
     * Überprüft, ob alle Schiffe auf dem Spielfeld gesunken sind, und aktualisiert den Status entsprechend.
     */
	 private void checkAllShipsSunk() {
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if (cells[row][col].hasShip() && !cells[row][col].getShip().isSunk()) {
                    allShipsSunk = false;
                    return;
                }
            }
        }
        allShipsSunk = true;
    }

	/**
     * \brief Überprüft, ob alle Schiffe gesunken sind
     *
     * @return True, wenn alle Schiffe gesunken sind, sonst False
     */
	 public boolean allShipsSunk() {
        return allShipsSunk;
	 }
    
    /**
     * \brief Entfernt ein Schiff vom Spielfeld
     *
     * Entfernt das angegebene Schiff und markiert die Zellen als unbesetzt.
     *
     * @param ship Das zu entfernende Schiff
     */
	 public void removeShip(Ship ship) {
        for (Cell cell : ship.getOccupiedCells()) {
            cell.removeShip();
        }
     }
    
    /**
     * \brief Gibt die Gesamtzahl der von Schiffen belegten Zellen zurück
     *
     * @return Die Anzahl der Zellen, die von Schiffen belegt sind
     */
     public int getTotalShipCells() {
        int count = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (cells[i][j].isOccupied()) {
                    count++;
                }
            }
        }
        return count;
     }
 }