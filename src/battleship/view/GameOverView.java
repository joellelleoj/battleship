package battleship.view;

import java.awt.*;
import javax.swing.*;

/**
 * \brief Darstellung der Game-Over Ansicht
 *
 * Erstellt die grafische Benutzeroberfläche für das Game-Over Fenster.
 * Sie zeigt den Gewinner des Spiels an und bietet eine Schaltfläche zum Beenden des Spiels.
 * @see GameOverController Klasse zur Steuerung des Fensters
 */
public class GameOverView { 
    private JFrame window;
    private JButton exitButton;

    /**
     * \brief Konstruktor der GameOverView Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten.
     * Zeigt den Namen des Gewinners und bietet Schaltflächen zum Beenden des Spiels.
     *
     * @param winnerName Der Name des Spielers, der das Spiel gewonnen hat
     */
	public GameOverView(String winnerName) {
		
		window = new JFrame("Game Over");
		window.setSize(350, 200);
		window.setResizable(false);
		window.setLocationRelativeTo(null);
		window.getContentPane().setBackground(new Color(255, 204, 229));
		window.setLayout(new BorderLayout());
		window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	        
	    JLabel winnerLabel = new JLabel(winnerName, SwingConstants.CENTER);
	    winnerLabel.setFont(new Font("Monospaced", Font.BOLD, 20));
	    winnerLabel.setForeground(new Color(255, 51, 153));
	    window.add(winnerLabel, BorderLayout.CENTER);
			
	    JPanel controlPanel = new JPanel();
        controlPanel.setBackground(new Color(255, 204, 229));

        exitButton = GuiManager.createButton("Exit", 15);
        controlPanel.add(exitButton);

        window.add(controlPanel, BorderLayout.SOUTH);

        window.setVisible(true);
    }	

    /**
     * \brief Zugriff auf den Exit-Button
     *
     * Gibt den Exit-Button zurück, um auf Benutzeraktionen reagieren zu können.
     *
     * @return Der Button zum Beenden des Spiels
     * @see GameOverController
     */
    public JButton getExitButton() {
    	return exitButton;
    }
    
    /**
     * \brief Schließt das Game-Over Fenster
     *
     * Schließt das Fenster der Game-Over-Ansicht.
     *
     * @see GameOverController
     */
    public void disposeWindow() {
        window.dispose();
    }
    
}
