package battleship.controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;

import battleship.model.Player;
import battleship.model.Ship;
import battleship.view.GuiManager;
import battleship.view.ShipPlacementView;

/**
 * \brief Steuerung für die Schiffsplatzierung
 *
 * Steuert die Logik für die Platzierung von Schiffen auf dem Spielfeld.
 * Sie verwaltet die Platzierung der Schiffe durch die Spieler, die Drehung der Schiffe, das Rückgängigmachen der letzten Platzierung
 * und das Bestätigen der Platzierung, bevor das Spiel beginnt.
 *
 * @see ShipPlacementView Die Ansicht, die die Benutzeroberfläche für die Schiffsplatzierung darstellt.
 * @see Player Die Modellklasse, die die Spieler des Spiels repräsentiert.
 */
public class ShipPlacementController {
	private Player player1;
	private Player player2;
	private Player currentPlayer;
	//private ShipPlacementView player1View;
	private ShipPlacementView player2View;
	private ShipPlacementView currentView;
	
    private int[] shipSizes = {5, 4, 4, 3, 3, 3, 2, 2, 2, 2};
    private int currentShipIndex = 0;
    private boolean isHorizontal = true;
    private Stack<ShipPlacement> placementHistory;

    private String[] shipDescriptions = {
    	    "Battleship (5 spaces)",
    	    "Cruiser (4 spaces)",
    	    "Cruiser (4 spaces)",
    	    "Destroyer (3 spaces)",
    	    "Destroyer (3 spaces)",
    	    "Destroyer (3 spaces)",
    	    "Submarine (2 spaces)",
    	    "Submarine (2 spaces)",
    	    "Submarine (2 spaces)",
    	    "Submarine (2 spaces)"
    	};
    
    /**
     * \brief Konstruktor der ShipPlacementController-Klasse
     *
     * Initialisiert den Controller und setzt den ersten Spieler und die erste Ansicht.
     *
     * @param player1View Die Ansicht für die Platzierung der Schiffe des ersten Spielers
     * @param player1 Der erste Spieler
     * @param player2 Der zweite Spieler
     */
    public ShipPlacementController(ShipPlacementView player1View, Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.currentView = player1View;
        this.placementHistory = new Stack<>();
        initController(player1View);
        updateShipDescription();
    }	
    
    /**
     * \brief Initialisiert die Steuerelemente der Ansicht
     *
     * Setzt die ActionListener für die Gitter-Schaltflächen und die Steuerungsschaltflächen 
     * (Drehen, Rückgängig, Bestätigen).
     *
     * @param view Die Ansicht, die initialisiert werden soll
     */
    private void initController(ShipPlacementView view) {
    	JButton[][] gridButtons = view.getGridButtons();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                gridButtons[i][j].addActionListener(new ShipPlacementHandler(i, j));
            }
        }
        
        view.getRotateButton().addActionListener(e -> rotate());
        view.getUndoButton().addActionListener(e -> undoPlacement());
        view.getConfirmButton().addActionListener(e -> confirmPlacement());
    }
    
    /**
     * \brief Wechselt die Ausrichtung des Schiffs
     *
     * Ändert die Ausrichtung des Schiffs zwischen horizontal und vertikal.
     */
    private void rotate() {
    	isHorizontal = !isHorizontal;
    }
    
    /**
     * \brief Macht die letzte Schiffsplatzierung rückgängig
     *
     * Entfernt das zuletzt platzierte Schiff vom Spielfeld und stellt die vorherige Situation wieder her.
     */
    private void undoPlacement() {
    	if (!placementHistory.isEmpty()) {
            ShipPlacement lastPlacement = placementHistory.pop();
            
            for (int[] coord : lastPlacement.getCoordinates()) {
                int row = coord[0];
                int col = coord[1];
                currentPlayer.getGrid().getCell(row, col).setOccupied(false);
                currentView.getGridButtons()[row][col].setBackground(Color.WHITE);
            }
            currentShipIndex--;
            updateShipDescription();
            currentView.getConfirmButton().setVisible(false);
        }
    }
    
    /**
     * \brief Bestätigt die Platzierung der Schiffe des aktuellen Spielers
     *
     * Speichert das aktuelle Spielfeld des Spielers. Wenn der erste Spieler fertig ist, wechselt der Controller zum zweiten Spieler.
     * Wenn beide Spieler fertig sind, wird der Münzwurf-Controller gestartet.
     */
    private void confirmPlacement() {
    	currentPlayer.saveGrid();

        if (currentPlayer == player1) {
            currentView.disposeWindow();
            currentPlayer = player2;
            player2View = new ShipPlacementView(player2.getName());
            currentView = player2View;
            currentShipIndex = 0;
            placementHistory.clear();
            initController(player2View);
            updateShipDescription();
        } else {
            currentView.disposeWindow();
            new CoinTossController(player1, player2);        
        }
    }
    
    /**
     * \brief Aktualisiert die Beschreibung des aktuell zu platzierenden Schiffs
     *
     * Setzt den Text, der anzeigt, welches Schiff als nächstes platziert wird. Wenn alle Schiffe platziert wurden, wird der Bestätigungsbutton angezeigt.
     */
    private void updateShipDescription() {
        if (currentShipIndex < shipDescriptions.length) {
            currentView.setShipName("Placing: " + shipDescriptions[currentShipIndex]);
            } else {
            currentView.setShipName("All ships placed. Ready to confirm.");
            currentView.showConfirmButton();
        }
    }
    
    /**
     * \brief Innere Klasse zur Handhabung der Schiffsplatzierungen
     *
     * Diese Klasse handhabt die Ereignisse, die auftreten, 
     * wenn der Benutzer eine Zelle auswählt, um ein Schiff zu platzieren.
     */
    private class ShipPlacementHandler implements ActionListener {
        private int row, col;

        /**
         * \brief Konstruktor der ShipPlacementHandler-Klasse
         *
         * Initialisiert den Handler mit den Reihen- und Spaltenkoordinaten der Zelle, auf die geklickt wird.
         *
         * @param row Die Zeilenposition der Zelle
         * @param col Die Spaltenposition der Zelle
         */
        public ShipPlacementHandler(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public void actionPerformed(ActionEvent e) {
        	if (currentShipIndex >= shipSizes.length) {
        		GuiManager.optionPane();              
                JOptionPane.showMessageDialog(currentView.getWindow(),
                        "All ships have been placed. Please confirm.",
                        "Placement Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        	
            int shipSize = shipSizes[currentShipIndex];
            
            if (canPlaceShip(row, col, shipSize)) {
                placeShip(row, col, shipSize);
                currentShipIndex++;
                updateShipDescription();
                
                if (currentShipIndex >= shipSizes.length) {
                    currentView.showConfirmButton();
                } 
            } else {            	          
            	GuiManager.optionPane();
                JOptionPane.showMessageDialog(currentView.getWindow(),
                        "Invalid placement. Try again.",
                        "Placement Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        /**
         * \brief Überprüft, ob ein Schiff an der angegebenen Position platziert werden kann
         *
         * @param row Die Zeilenposition der Startzelle
         * @param col Die Spaltenposition der Startzelle
         * @param size Die Größe des zu platzierenden Schiffs
         * @return True, wenn das Schiff platziert werden kann, sonst False
         */
        private boolean canPlaceShip(int row, int col, int size) {
            int startRow = Math.max(0, row - 1);
            int endRow = Math.min(9, row + (isHorizontal ? 0 : size - 1) + 1);
            int startCol = Math.max(0, col - 1);
            int endCol = Math.min(9, col + (isHorizontal ? size - 1 : 0) + 1);

            for (int r = startRow; r <= endRow; r++) {
                for (int c = startCol; c <= endCol; c++) {
                    if (currentPlayer.getGrid().getCell(r, c).isOccupied()) {
                        return false;
                    }
                }
            }

            if (isHorizontal) {
                if (col + size > 10) return false;
                for (int i = 0; i < size; i++) {
                    if (currentPlayer.getGrid().getCell(row, col + i).isOccupied()) {
                        return false;
                    }
                }
            } else {
                if (row + size > 10) return false;
                for (int i = 0; i < size; i++) {
                    if (currentPlayer.getGrid().getCell(row + i, col).isOccupied()) {
                        return false;
                    }
                }
            }
            return true;
        }

        /**
         * \brief Platziert ein Schiff auf dem Spielfeld
         *
         * Platziert das Schiff an den angegebenen Koordinaten und speichert die Platzierung in der Historie.
         *
         * @param row Die Zeilenposition der Startzelle
         * @param col Die Spaltenposition der Startzelle
         * @param size Die Größe des zu platzierenden Schiffs
         */
        private void placeShip(int row, int col, int size) {
            int[][] coordinates = new int[size][2];
            Ship newShip = new Ship(size);
            
            for (int i = 0; i < size; i++) {
                if (isHorizontal) {
                    currentPlayer.getGrid().getCell(row, col + i).setShip(newShip);
                    currentView.getGridButtons()[row][col + i].setBackground(new Color(255,153,204));
                    coordinates[i] = new int[]{row, col + i};
                } else {
                    currentPlayer.getGrid().getCell(row + i, col).setShip(newShip);
                    currentView.getGridButtons()[row + i][col].setBackground(new Color(255,153,204));
                    coordinates[i] = new int[]{row + i, col};
                }
            }
            newShip.setOccupiedCells(coordinates);
            placementHistory.push(new ShipPlacement(coordinates));
        }
    }

    
    /**
     * \brief Innere Klasse zur Speicherung der Schiffsplatzierungen
     *
     * Diese Klasse speichert die Koordinaten der Zellen, die von einem Schiff belegt werden, um die Platzierung bei Bedarf rückgängig machen zu können.
     */
    private static class ShipPlacement {
        private final int[][] coordinates;

        /**
         * \brief Konstruktor der ShipPlacement-Klasse
         *
         * Initialisiert die Schiffsplatzierung mit den angegebenen Koordinaten.
         *
         * @param coordinates Die Koordinaten der Zellen, die von dem Schiff belegt werden
         */
        public ShipPlacement(int[][] coordinates) {
            this.coordinates = coordinates;
        }

        /**
         * \brief Gibt die Koordinaten der Schiffsplatzierung zurück
         *
         * @return Die Koordinaten der Zellen, die von dem Schiff belegt werden
         */
        public int[][] getCoordinates() {
            return coordinates;
        }
    }
}

