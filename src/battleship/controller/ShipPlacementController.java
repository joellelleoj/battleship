package battleship.controller;

import javax.swing.*;

import java.awt.event.*;

import battleship.model.Grid;
import battleship.model.Player;
import battleship.model.Ship;
import battleship.view.GridButtonView;
import battleship.view.GuiManager;
import battleship.view.ShipPlacementView;

/**
 * \brief Steuerung für die Schiffsplatzierung
 *
 * Steuert die Logik für die Platzierung von Schiffen auf dem Spielfeld.
 * Sie verwaltet die Platzierung der Schiffe durch die Spieler, die Drehung der Schiffe, das Rückgängigmachen der letzten Platzierung
 * und das Bestätigen der Platzierung, bevor das Spiel beginnt.
 * @see ShipPlacementView Die Ansicht, die die Benutzeroberfläche für die Schiffsplatzierung darstellt.
 * @see Player Die Modellklasse, die die Spieler des Spiels repräsentiert.
 */
public class ShipPlacementController {
	private Player player1;
	private Player player2;
	private Player currentPlayer;
	private ShipPlacementView view;
	
    private int[] shipSizes = {5, 4, 4, 3, 3, 3, 2, 2, 2, 2};
    private int currentShipIndex = 0;
    private boolean isHorizontal = true;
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
     * @param player1View Die Ansicht für die Platzierung der Schiffe des ersten Spielers
     * @param player1 Der erste Spieler
     * @param player2 Der zweite Spieler
     */
    public ShipPlacementController(ShipPlacementView player1View, Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.view = player1View;
        initController();
        updateShipDescription();
    }	
    
    /**
     * \brief Initialisiert die Steuerelemente der Ansicht
     *
     * Setzt die ActionListener für die Gitter-Schaltflächen und die Steuerungsschaltflächen 
     * (Drehen, Rückgängig, Bestätigen).
     * @param view Die Ansicht, die initialisiert werden soll
     */
    private void initController() {
    	GridButtonView[][] gridButtons = view.getGridButtons();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                gridButtons[i][j].getButton().addActionListener(createPlacementActionListener(i, j));           
                }
        }
        view.getButton("rotateButton").addActionListener(e -> rotate());
        view.getButton("undoButton").addActionListener(e -> undoPlacement());
        view.getButton("confirmButton").addActionListener(e -> confirmPlacement());
    }
    
    /**
     * \brief Aktualisiert die Beschreibung des aktuell zu platzierenden Schiffs
     */
    private void updateShipDescription() {
        if (currentShipIndex < shipDescriptions.length) {
        	view.setShipName("Placing: " + shipDescriptions[currentShipIndex]);
            } else {
            	view.setShipName("All ships placed. Ready to confirm.");
            	view.showConfirmButton();
        }
    }
    
    
    /**
     * \brief Wechselt die Ausrichtung des Schiffs
     */
    private void rotate() {
    	isHorizontal = !isHorizontal;
    }
    
    
    /**
     * \brief Macht die letzte Schiffsplatzierung rückgängig
     */
    private void undoPlacement() {
    	currentPlayer.removeLastPlacedShip();
        updateGrid();
        currentShipIndex--;
        updateShipDescription();
        view.getButton("confirmButton").setVisible(false);
    }
    
    /**
     * \brief Bestätigt die Platzierung der Schiffe des aktuellen Spielers
     *
     * Speichert das aktuelle Spielfeld des Spielers. Wenn der erste Spieler fertig ist, wechselt der Controller zum zweiten Spieler.
     * Wenn beide Spieler fertig sind, wird der Münzwurf-Controller gestartet.
     */
    private void confirmPlacement() {
        if (currentPlayer == player1) {
            view.getWindow().dispose();
            currentPlayer = player2;
            view = new ShipPlacementView(player2.getName());
            currentShipIndex = 0;
            initController();
            updateShipDescription();
        } else {
            view.getWindow().dispose();
            new CoinTossController(player1, player2);        
        }
    }
    
    
    /**
     * \brief Erstellt einen ActionListener für die Schiffsplatzierung
     *
     * Diese Methode handhabt die Ereignisse, die auftreten, 
     * wenn der Benutzer eine Zelle auswählt, um ein Schiff zu platzieren.
     *
     * @param row Die Zeile, in der das Schiff platziert werden soll
     * @param col Die Spalte, in der das Schiff platziert werden soll
     * @return Ein ActionListener, der die Schiffsplatzierung handhabt
     */
    private ActionListener createPlacementActionListener(int row, int col) {
        return e -> {
        	if (currentShipIndex >= shipSizes.length) {
        		GuiManager.optionPane();              
                JOptionPane.showMessageDialog(view.getWindow(),
                        "All ships have been placed. Please confirm.",
                        "Placement Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        	
            Ship newShip = new Ship(shipSizes[currentShipIndex]);
            
            if (currentPlayer.placeShip(newShip, row, col, isHorizontal)) {
                updateGrid();
                currentShipIndex++;
                updateShipDescription();

                if (currentShipIndex >= shipSizes.length) {
                	view.showConfirmButton();
                }
            } else {
                GuiManager.optionPane();
                JOptionPane.showMessageDialog(view.getWindow(),
                        "Invalid placement. Try again.",
                        "Placement Error", JOptionPane.ERROR_MESSAGE);
            }
        };
    }

    /**
     * \brief Aktualisiert die Schaltflächen im Gitter basierend auf dem aktuellen Zustand des Spielfelds
     *
     * Durchläuft das Spielfeld des Spielers und setzt den Zustand der Schaltflächen entsprechend.
     */
    private void updateGrid() {
        Grid grid = currentPlayer.getGrid();
        GridButtonView[][] gridButtons = view.getGridButtons();
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                if (grid.getCell(row, col).hasShip()) {
                    gridButtons[row][col].setButtonState(GridButtonView.ButtonState.SHIP, 30, 30);
                    } else {
                      gridButtons[row][col].setButtonState(GridButtonView.ButtonState.DEFAULT, 30, 30);
                }
            }
        }
    }
} 