package battleship.controller;

import battleship.model.*;
import battleship.view.DebugModeView;
import battleship.view.GridButtonView;
import battleship.model.Player;

/**
 * \brief Steuerungsklasse für den Debug-Modus
 *
 * Erweitert die Spiellogik um Debug-Funktionen, die es ermöglichen, das Spiel zu manipulieren,
 * Der Spieler kann den Spielzug selber wechseln, den Nebel auf den Spielfeldern entfernen 
 * oder hinzufügen und einen automatischen Sieg erzwingen.
 * @see GameBoardController Die Hauptsteuerungsklasse für das Spiel.
 * @see DebugModeView Die Ansicht, die die Debug-Optionen darstellt.
 */
public class DebugMode extends GameBoardController{
	private DebugModeView debugModeView;
	GridButtonView[][] player1Buttons;
	GridButtonView[][] player2Buttons;

	/**
     * \brief Konstruktor der DebugMode Klasse
     *
     * Initialisiert den Debug-Modus, setzt die Spieler und die Debug-Ansicht, und richtet die Steuerung ein.
     *
     * @param player1 Der erste Spieler
     * @param player2 Der zweite Spieler
     * @param playerOneStarts Boolean-Wert, der angibt, ob Spieler 1 das Spiel beginnt
     */
	public DebugMode(Player player1, Player player2, boolean playerOneStarts) {
		super(player1, player2, playerOneStarts);
		
		boardView = super.boardView;
		this.player1Buttons = boardView.getPlayerOneButtons();
		this.player2Buttons = boardView.getPlayerTwoButtons();
			
		debugModeView = new DebugModeView(boardView);
		initDebugModeController();
	}
	
	 /**
     * \brief Initialisiert die Steuerung des Debug-Modus
     *
     * Verknüpft die Debug-Schaltflächen mit den entsprechenden Aktionen:
     * Spielerwechsel, Nebel anwenden/entfernen und automatischer Sieg.
     */
	public void initDebugModeController() {
        debugModeView.getButton("switchTurnButton").addActionListener(e -> switchTurn());
		
        debugModeView.getButton("autoWinButton").addActionListener(e -> {
        	autoWin(player1Turn ? player1 : player2);
        });
		
        debugModeView.getButton("applyFogButton").addActionListener(e -> {
            applyFog(player1, player2Buttons);
            applyFog(player2, player1Buttons);
        });
		
        debugModeView.getButton("removeFogButton").addActionListener(e -> {
            removeFog(player1, player2Buttons);
            removeFog(player2, player1Buttons);
        });
	}
	
	/**
     * \brief Erzwingt einen automatischen Sieg für den aktuellen Spieler
     *
     * Beendet das Spiel und erklärt den aktuellen Spieler zum Gewinner.
     * @param currentPlayer Der Spieler, der den automatischen Sieg erhält
     */
	private void autoWin(Player currentPlayer) {
		while(currentPlayer.getHitCount() < 30) {
			currentPlayer.incrementHitCount();
		}
		checkGameStatus(currentPlayer);
	
	  /**
     * \brief Wendet den Nebel auf das Spielfeld an
     *
     * Deaktiviert die Anzeige von Schiffen auf den Feldern, die nicht getroffen wurden, und setzt die Standardanzeige zurück.
     *
     * @param player Der Spieler, dessen Gitter aktualisiert wird
     * @param buttons Das Gitter der Schaltflächen, das aktualisiert wird
     */
	 private void applyFog(Player player, GridButtonView[][] buttons) {
	        for (int row = 0; row < 10; row++) {
	            for (int col = 0; col < 10; col++) {
	                Cell cell = player.getGrid().getCell(row, col);
	                GridButtonView button = buttons[row][col];

	                if (!cell.isHit()) {
	                	if (cell.isMarked()) {
	                		button.setButtonState(GridButtonView.ButtonState.MARKED, 35, 35);
	                        cell.setMarked(true); 

	                	} else {
	                		button.setButtonState(GridButtonView.ButtonState.DEFAULT, 35, 35);
	                        cell.setMarked(false);
	                	}
	       
	                } else {
	                    if (cell.hasShip()) {
	                    	button.setButtonState(GridButtonView.ButtonState.HIT, 35, 35); 
	                    } else {
	                    	button.setButtonState(GridButtonView.ButtonState.MISS, 35, 35);
	                    }
	                }
	            }
	        }
	    }
		
	 
	 /**
	  * \brief Entfernt den Nebel vom Spielfeld
	  *
	  * Zeigt die Schiffe und leere Felder an, die zuvor durch den Nebel verdeckt waren.
	  *
	  * @param player Der Spieler, dessen Gitter aktualisiert wird
	  * @param buttons Das Gitter der Schaltflächen, das aktualisiert wird
	  */
	 private void removeFog(Player player, GridButtonView[][] buttons) {
	        for (int row = 0; row < 10; row++) {
	            for (int col = 0; col < 10; col++) {
	                Cell cell = player.getGrid().getCell(row, col);
	                GridButtonView button = buttons[row][col];

	                if (cell.isHit()) {
	                    if (cell.hasShip()) {
	                    	button.setButtonState(GridButtonView.ButtonState.HIT, 35, 35);
	                    	button.setButtonState(GridButtonView.ButtonState.SHIP, 35, 35);
	                    	} else {
	                    	button.setButtonState(GridButtonView.ButtonState.MISS, 35, 35); 
	                    }
	                } else {
	                    if (cell.hasShip()) {
	                    	button.setButtonState(GridButtonView.ButtonState.SHIP, 35, 35); 
	                    } else {
	                        button.setButtonState(GridButtonView.ButtonState.WATER, 35, 35); 
	                    }
	                }
	            }
	        }
	    }
	}
	
