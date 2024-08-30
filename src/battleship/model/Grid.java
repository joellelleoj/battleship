package battleship.model;

import java.util.Stack;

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
	private Cell[][] cells = new Cell[10][10];
    private final Stack<Ship> shipPlacementHistory;
	
	 /**
     * \brief Konstruktor der Grid-Klasse
     *
     * Initialisiert das Spielfeld mit einem 10x10-Gitter von Zellen 
     * und setzt den Status "alle Schiffe gesunken" auf false.
     */
	public Grid() {
        shipPlacementHistory = new Stack<>();
		for (int row = 0; row < 10; row++) {
			for (int col = 0; col < 10; col++) {
				cells[row][col] = new Cell(row, col);
			}
	}}

	
	/**
     * \brief Gibt die Zelle an der angegebenen Position zurück
     *
     * @param row Die Zeilenposition der Zelle
     * @param col Die Spaltenposition der Zelle
     * @return Die Zelle an der angegebenen Position oder null, wenn die Position außerhalb des Gitters liegt
     */
	public Cell getCell(int row, int col) {
        return cells[row][col];
    }
	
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

  
	public void removeLastPlacedShip() {
        if (!shipPlacementHistory.isEmpty()) {
            Ship lastShip = shipPlacementHistory.pop();
            for (int i = 0; i < lastShip.getSize(); i++) {
                int row = lastShip.isHorizontal() ? lastShip.getStartRow() : lastShip.getStartRow() + i;
                int col = lastShip.isHorizontal() ? lastShip.getStartCol() + i : lastShip.getStartCol();
                cells[row][col].removeShip();
            }
        }
    
    }
}

	


    
    
