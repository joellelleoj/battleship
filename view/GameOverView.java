package aopprojecttest.view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import aopprojecttest.controller.StartController;

/**
 * \brief Darstellung der Game-Over Ansicht
 *
 * Die Klasse erstellt die grafische Benutzeroberfläche für das Game-Over Fenster.
 */
public class GameOverView { 
    private JFrame window;
	private JButton replayButton;
    private JButton exitButton;

    /**
     * \brief Konstruktor der GameOverView Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten für den Game-Over-Bildschirm.
     * Zeigt den Namen des Gewinners und bietet Schaltflächen zum Neustarten oder Beenden des Spiels.
     *
     * @param winnerName Der Name des Spielers, der das Spiel gewonnen hat
     * @see StartView Die Startansicht, zu der zurückgekehrt wird, wenn das Fenster geschlossen wird.
     */
	public GameOverView(String winnerName) {
		
		window = new JFrame("Game Over");
		window.setSize(350, 200);
		window.setResizable(false);
		window.setLocationRelativeTo(null);
		window.getContentPane().setBackground(new Color(255, 204, 229));
		window.setLayout(new BorderLayout());
		window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

		window.addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent e) {
	            	window.dispose();
	            	StartView startView = new StartView();
	                new StartController(startView);
	            }
	        });
	        
	    JLabel winnerLabel = new JLabel(winnerName, SwingConstants.CENTER);
	    winnerLabel.setFont(new Font("Monospaced", Font.BOLD, 20));
	    winnerLabel.setForeground(new Color(255, 51, 153));
	    window.add(winnerLabel, BorderLayout.CENTER);
			
		JPanel controlPanel = new JPanel();
		controlPanel.setBackground(new Color(255, 204, 229));
	      
	    replayButton = createButton("Replay");
	    exitButton = createButton("Exit");
	    controlPanel.add(replayButton);
	    controlPanel.add(exitButton);
	        
        window.add(controlPanel, BorderLayout.SOUTH);
        
        window.setVisible(true);
		}
	
	/**
     * \brief Erstellt eine Schaltfläche
     *
     * Erstellt eine Schaltfläche mit dem angegebenen Text und setzt das Design der Schaltfläche.
     *
     * @param text Der Text, der auf der Schaltfläche angezeigt werden soll
     * @return Gibt die erstellte Schaltfläche zurück
     */
	private JButton createButton(String text) {
		JButton button = new JButton(text);
		button.setFont(new Font("Monospaced", Font.BOLD, 15));
        button.setBackground(new Color(255, 153, 204));
        button.setForeground(new Color(255, 51, 153));
        return button;
	}
	
	/**
     * \brief Setzt die Aktion für den Replay-Button
     *
     * Verbindet einen ActionListener mit der Schaltfläche zum Starten eines neuen Spiels.
     *
     * @param actionListener Der ActionListener, der beim Klicken auf die Schaltfläche ausgeführt wird
     * @see GameOverController
     */
	public void setReplayButtonAction(ActionListener actionListener) {
        replayButton.addActionListener(actionListener);
    }

	/**
     * \brief Setzt die Aktion für den Exit-Button
     *
     * Verbindet einen ActionListener mit der Schaltfläche zum Beenden des Spiels.
     *
     * @param actionListener Der ActionListener, der beim Klicken auf die Schaltfläche ausgeführt wird
     * @see GameOverController
     */
    public void setExitButtonAction(ActionListener actionListener) {
        exitButton.addActionListener(actionListener);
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
