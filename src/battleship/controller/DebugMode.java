package battleship.controller;

import java.awt.*;
import javax.swing.*;
import battleship.model.*;
import battleship.view.DebugModeView;
import battleship.view.GuiManager;
import battleship.model.Player;

/**
 * \brief Steuerungsklasse für den Debug-Modus
 *
 * Diese Klasse erweitert die Spiellogik um Debug-Funktionen, die es ermöglichen, das Spiel zu manipulieren,
 * indem der Spieler den Spielzug wechselt, Nebel entfernt oder hinzufügt und ein Spiel automatisch gewinnt.
 *
 * @see GameBoardController Die Hauptsteuerungsklasse für das Spiel.
 * @see DebugModeView Die Ansicht, die die Debug-Optionen darstellt.
 */
public class DebugMode extends GameBoardController{
	private DebugModeView debugModeView;
	JButton[][] player1Buttons;
    JButton[][] player2Buttons;
	private boolean player1Turn;
    ImageIcon resizedIcon = GuiManager.createImageIcon(40, 40);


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
		
		this.player1Turn = playerOneStarts;
		boardView = super.boardView;
		this.player1Buttons = boardView.getPlayerOneButtons();
		this.player2Buttons = boardView.getPlayerTwoButtons();
			
		debugModeView = new DebugModeView();
		initDebugModeController();
	}
	
	 /**
     * \brief Initialisiert die Steuerung des Debug-Modus
     *
     * Weist den Schaltflächen des Debug-Modus die entsprechenden Aktionen zu.
     */
	public void initDebugModeController() {
        debugModeView.getswitchTurnButton().addActionListener(e -> switchTurn());
		
        debugModeView.getautoWinButton().addActionListener(e -> {
            if (player1Turn) {
                autoWin(player1);
            } else {
                autoWin(player2);
            }
        });
		
        debugModeView.getApplyFogButton().addActionListener(e -> {
            applyFog(player1, player2Buttons);
            applyFog(player2, player1Buttons);
        });
		
        debugModeView.getRemoveFogButton().addActionListener(e -> {
            removeFog(player1, player2Buttons);
            removeFog(player2, player1Buttons);
        });
	}
	
	/**
     * \brief Erzwingt einen automatischen Sieg für den aktuellen Spieler
     *
     * Beendet das Spiel und erklärt den aktuellen Spieler zum Gewinner.
     *
     * @param currentPlayer Der Spieler, der den automatischen Sieg erhält
     */
	private void autoWin(Player currentPlayer) {
			 endGame(currentPlayer.getName() + " Wins");

			
	}
	
	  /**
     * \brief Wendet den Nebel auf das Spielfeld an
     *
     * Deaktiviert die Anzeige von Schiffen auf den Feldern, die nicht getroffen wurden, und setzt die Standardanzeige zurück.
     *
     * @param player Der Spieler, dessen Gitter aktualisiert wird
     * @param buttons Das Gitter der Schaltflächen, das aktualisiert wird
     */
	 private void applyFog(Player player, JButton[][] buttons) {
	        for (int row = 0; row < 10; row++) {
	            for (int col = 0; col < 10; col++) {
	                Cell cell = player.getGrid().getCell(row, col);
	                JButton button = buttons[row][col];

	                if (!cell.isHit()) {
	                    if (cell.isMarked()) {
	                        button.setBackground(new Color(0, 255, 128)); 
	                    } else {
	                        button.setBackground(Color.WHITE); 
	                        button.setIcon(null);
	                    }
	                } else {
	                    if (cell.isOccupied()) {
	                        button.setIcon(resizedIcon); 
	                    } else {
	                        button.setBackground(new Color(24, 168, 216)); 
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
	 private void removeFog(Player player, JButton[][] buttons) {

	        for (int row = 0; row < 10; row++) {
	            for (int col = 0; col < 10; col++) {
	                Cell cell = player.getGrid().getCell(row, col);
	                JButton button = buttons[row][col];

	                if (cell.isHit()) {
	                    if (cell.isOccupied()) {
	                        button.setIcon(resizedIcon); 
	                      //  button.setBackground(new Color(255, 153, 204)); 
	                    } else {
	                        button.setBackground(new Color(24, 168, 216)); 
	                    }
	                } else {
	                    if (cell.isOccupied()) {
	                        button.setBackground(new Color(255, 153, 204)); 
	                        button.setIcon(null); 
	                    } else {
	                        button.setBackground(new Color(204, 255, 255)); 
	                    }
	                }
	            }
	        }
	    }

	    
	 /**
	  * \brief Gibt die Debug-Ansicht zurück
	  *
	  * @return Die Debug-Ansicht
	  */
	 public DebugModeView getDebugModeView() {
	        return this.debugModeView;
	 }

}
	
