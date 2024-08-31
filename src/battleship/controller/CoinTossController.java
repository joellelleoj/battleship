package battleship.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import battleship.model.Player;
import battleship.view.CoinTossView;

/**
 * \brief Steuerung für den Münzwurf
 *
 * Verwaltet die Logik für den Münzwurf, um zu bestimmen, welcher Spieler das Spiel beginnt.
 * Sie zeigt das Ergebnis des Münzwurfs an und initialisert den Spielstart, 
 * entweder im Debug-Modus oder im normalen Modus.
 * @see CoinTossView Ansichtsklasse, die das Fenster für den Münzwurf verwaltet.
 */
public class CoinTossController {
	private CoinTossView view;
    private Player player1;
    private Player player2;
    private boolean isDebugOn;

    /**
     * \brief Konstruktor der CoinTossController Klasse
     *
     * Setzt die beiden Spieler, die View-Komponente,  den aktuellen Status
     * des  Debug-Modus und initialisiert die Steuerung für den Münzwurf.
     * @param player1 Der erste Spieler
     * @param player2 Der zweite Spieler
     */
    public CoinTossController(Player player1, Player player2) {
    	this.player1 = player1;
    	this.player2 = player2;
    	this.view = new CoinTossView();
    	this.isDebugOn = StartController.isDebugOn();
    	view.setTossButtonAction(new TossCoinAction());
    }
    
    
    /**
     * \brief Innere Klasse zur Handhabung der Münzwurfaktion
     *
     * Wird aufgerufen, wenn der Benutzer auf die Schaltfläche zum Münzwurf klickt.
     * Sie bestimmt zufällig, welcher Spieler das Spiel beginnt.
     */
    private class TossCoinAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
        	 boolean playerOneStarts = Math.random() < 0.5;
        	 view.setResultText(playerOneStarts ? "Player 1 starts" : "Player 2 starts");
        	 view.setTossButtonText("Start Game");
        	 view.removeTossButtonActionListeners();
        	 view.setTossButtonAction(new StartGameAction(playerOneStarts));
         }
     }
    
    /**
     * \brief Innere Klasse zur Handhabung des Spielstarts nach dem Münzwurf
     *
     * Wird aufgerufen, wenn der Benutzer nach dem Münzwurf auf die Schaltfläche zum Starten des Spiels klickt.
     */
    public class StartGameAction implements ActionListener {
        private boolean playerOneStarts;

        /**
         * \brief Konstruktor der StartGameAction Klasse
         *
         * Initialisiert die Spielstartaktion basierend darauf, ob Spieler 1 das Spiel beginnt.
         * @param playerOneStarts Boolean-Wert, der angibt, ob Spieler 1 das Spiel beginnt
         */
        public StartGameAction(boolean playerOneStarts) {
            this.playerOneStarts = playerOneStarts;
        }

        /**
         * \brief Startet das Spiel basierend auf dem aktuellen Modus
         *
         * Je nach Status des Debug-Modus wird entweder der Debug-Controller 
         * oder der normale GameBoardController initialisiert,um das Spiel zu starten.
         * Anschließend wird das Münzwurf-Fenster geschlossen.
         */
        public void actionPerformed(ActionEvent e) {
        	if (isDebugOn) {
        		new DebugMode(player1, player2, playerOneStarts);
        	} else {
        		new GameBoardController(player1, player2, playerOneStarts);
        		}
        	view.disposeWindow();
        }
    }
}
