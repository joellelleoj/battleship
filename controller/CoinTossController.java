package aopprojecttest.controller;

import aopprojecttest.model.Player;
import aopprojecttest.view.CoinTossView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * \brief Steuerungsklasse für den Münzwurf
 *
 * Die Klasse steuert den Münzwurf, der entscheidet, welcher Spieler das Spiel beginnt.
 * Sie initialisiert die Münzwurfansicht und legt die entsprechenden Aktionen für den Münzwurf 
 * und den Spielstart fest.
 *
 * @see GameController Die Steuerungsklasse, die das eigentliche Spiel startet.
 * @see Player Die Klasse, die die Informationen über die Spieler enthält.
 */
public class CoinTossController {
    private CoinTossView coinTossView;
    private Player playerOne;
    private Player playerTwo;
    /**
     * \brief Konstruktor der CoinTossController Klasse
     *
     * Initialisiert die Steuerungsklasse und die zugehörige Münzwurfansicht.
     * Setzt die Spieler, den Spielmodus und die Aktion für den Münzwurf.
     *
     * @param playerOne Der erste Spieler
     * @param playerTwo Der zweite Spieler
     * @param isOnePlayerMode Boolean-Wert, der angibt, ob es sich um einen Einzelspielermodus handelt
     * @see CoinTossView Die Ansicht, die den Münzwurf darstellt.
     */
    public CoinTossController(Player playerOne, Player playerTwo, boolean isOnePlayerMode) {
    	this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.coinTossView = new CoinTossView();
        coinTossView.setTossButtonAction(new TossCoinAction());
    }
    
    /**
     * \brief Innere Klasse zur Durchführung des Münzwurfs
     *
     * Die innere Klasse implementiert ActionListener und führt den Münzwurf durch, 
     * um zu entscheiden, welcher Spieler beginnt. Nach dem Münzwurf wird der Text des 
     * Buttons geändert und die Aktion zum Start des Spiels gesetzt.
     *
     * @see StartGameAction Die Aktion, die das Spiel startet
     */
    private class TossCoinAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
        	 boolean playerOneStarts = Math.random() < 0.5;
             coinTossView.setResultText(playerOneStarts ? "Player 1 starts!" : "Player 2 starts!");
             coinTossView.setTossButtonText("Start Game");
             coinTossView.removeTossButtonActionListeners();
             coinTossView.setTossButtonAction(new StartGameAction(playerOneStarts));
         }
     }

    /**
     * \brief Innere Klasse zum Starten des Spiels nach dem Münzwurf
     *
     * Die innere Klasse implementiert ActionListener und startet das Spiel basierend auf dem Ergebnis des Münzwurfs.
     *
     * @param playerOneStarts Boolean-Wert, der angibt, ob Spieler 1 das Spiel beginnt
     * @see GameController Die Steuerungsklasse, die das Spiel leitet
     */
    private class StartGameAction implements ActionListener {
        private boolean playerOneStarts;

        public StartGameAction(boolean playerOneStarts) {
            this.playerOneStarts = playerOneStarts;
        }

        public void actionPerformed(ActionEvent e) {
            new GameController(playerOne, playerTwo, playerOneStarts);
            coinTossView.disposeWindow();
        }
    }
}