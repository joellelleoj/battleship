package battleship.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * \brief Darstellung des Fensters für den Münzwurf
 *
 * Erzeugt die grafische Benutzeroberfläche für den Münzwurf.
 * Sie bietet eine Schaltfläche zum Werfen der Münze und ein Label zur Anzeige des Ergebnisses.
 * @see CoinTossController Klasse zur Steuerung des Münzwurfs
 */
public class CoinTossView {
	private JFrame window;
	private JLabel resultLabel;
	private JButton tossButton;
	
	/**
     * \brief Konstruktor der CoinTossView Klasse
     *
     * Initialisiert das Fenster und die zugehörigen GUI-Komponenten, 
     * wie die Schaltfläche zum Werfen der Münze und ein Label zur Anzeige des Ergebnisses.
     */
	public CoinTossView() {
		window = new JFrame("Coin Toss");
    	window.setSize(400, 200);
    	window.setResizable(false);
    	window.setLocationRelativeTo(null);
    	window.setLayout(new BorderLayout());
    	window.getContentPane().setBackground(null);
    	window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        resultLabel = new JLabel("Click to toss the coin", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Monospaced", Font.BOLD, 23));
        resultLabel.setForeground(new Color(255, 102, 178));
        window.add(resultLabel, BorderLayout.CENTER);

        tossButton = GuiManager.createButton("Toss Coin", 20);
        window.add(tossButton, BorderLayout.SOUTH);
        
        window.setVisible(true);
    }

    /**
     * \brief Setzt die Aktion für den Toss-Button
     * 
     * Verbindet einen ActionListener mit der Schaltfläche, der beim Klicken auf die Schaltfläche ausgeführt wird.
     * @param actionListener Der ActionListener, der beim Klicken auf die Schaltfläche ausgeführt wird
     * @see CoinTossController 
     */
    public void setTossButtonAction(ActionListener actionListener) {
        tossButton.addActionListener(actionListener);
    }

    /**
     * \brief Setzt den Ergebnistext
     *
     * Setzt den Text im Label, das das Ergebnis des Münzwurfs anzeigt.
     * @param text Der Text, der im Label als Ergebnis angezeigt wird
     * @see CoinTossController 
     */
    public void setResultText(String text) {
        resultLabel.setText(text);
    }

    /**
     * \brief Setzt den Text der Toss-Schaltfläche
     *
     * Ändert den Text, der auf der Schaltfläche zum Werfen der Münze angezeigt wird.
     * @param text Der Text, der auf der Schaltfläche angezeigt wird
     * @see CoinTossController
     */
    public void setTossButtonText(String text) {
        tossButton.setText(text);
    }

    /**
     * \brief Entfernt alle ActionListener der Toss-Schaltfläche
     *
     * Entfernt alle an der Schaltfläche zum Werfen der Münze angehängten ActionListener.
     * @see CoinTossController Klasse
     */
    public void removeTossButtonActionListeners() {
        for (ActionListener al : tossButton.getActionListeners()) {
            tossButton.removeActionListener(al);
        }
    }
    
    /**
     * \brief Schließt das Münzwurf Fenster
     *     
     * Schließt das Fenster der Münzwurf-Ansicht.
     * @see CoinTossController Klasse
     */
    public void disposeWindow() {
        window.dispose();
    }
}